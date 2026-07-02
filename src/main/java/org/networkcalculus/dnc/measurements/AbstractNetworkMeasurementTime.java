package org.networkcalculus.dnc.measurements;

import org.networkcalculus.dnc.AnalysisConfig;
import org.networkcalculus.dnc.network.server_graph.Flow;
import org.networkcalculus.dnc.network.server_graph.ServerGraph;
import org.networkcalculus.dnc.tandem.analyses.SeparateFlowAnalysis;
import org.networkcalculus.dnc.tandem.analyses.TotalFlowAnalysis;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

public abstract class AbstractNetworkMeasurementTime {

    protected List<Flow> getSortedFlows(ServerGraph sg) {
        List<Flow> flows = new ArrayList<>(sg.getFlows());
        flows.sort(Comparator.comparing(Flow::getId));
        return flows;
    }

    protected double measureTFA(ServerGraph sg, AnalysisConfig config) throws Exception {
        List<Flow> flows = getSortedFlows(sg);
        List<Double> times = new ArrayList<>();

        for (Flow f : flows) {
            TotalFlowAnalysis tfa = new TotalFlowAnalysis(sg, config);

            long start = System.nanoTime();
            tfa.performAnalysis(f);
            long end = System.nanoTime();

            long nanos = end - start;
            double millis = nanos / 1000000.0;
            times.add(millis);
        }
        return times.stream().mapToDouble(Double::doubleValue).average().orElse(Double.NaN);
    }

    protected double measureTimeSFA(ServerGraph sg, AnalysisConfig config) throws Exception {
        List<Flow> flows = getSortedFlows(sg);
        List<Double> times = new ArrayList<>();

        for (Flow f : flows) {
            SeparateFlowAnalysis sfa = new SeparateFlowAnalysis(sg, config);

            long start = System.nanoTime();
            sfa.performAnalysis(f);
            long end = System.nanoTime();

            long nanos = end - start;
            double millis = nanos / 1000000.0;
            times.add(millis);
            System.out.println("Flow" + f.getAlias() + "took " + millis + " milliseconds");
        }
        return times.stream().mapToDouble(Double::doubleValue).average().orElse(Double.NaN);
    }

    protected ArrayList<Double> measureDelaysSFA(ServerGraph sg, AnalysisConfig config) throws Exception {
        List<Flow> flows = getSortedFlows(sg);
        ArrayList<Double> delays = new ArrayList<>();

        int n = 20;
        System.out.println("number of flows inspected: " + n);
        if (flows.size() > n) {
            flows.subList(n, flows.size()).clear();
        }

        for (Flow f : flows) {
            System.out.println("Start Flow");
            SeparateFlowAnalysis sfa = new SeparateFlowAnalysis(sg, config);

            try {
                sfa.performAnalysis(f);
                double delay = sfa.getDelayBound().toDouble();
                delays.add(delay);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return delays;

    }

    protected void writeCsvDelay(String filename, String networkname, double delayOld, double delayNew)
            throws IOException {
        String directory = "src/main/java/org/networkcalculus/dnc/measurements/results/delay";
        Files.createDirectories(Paths.get(directory));
        String fullPath = directory + "/" + filename;

        String line = String.format(Locale.US, "%s,%f,%f%n", networkname, delayOld, delayNew);

        Files.write(Paths.get(fullPath), line.getBytes(StandardCharsets.UTF_8), StandardOpenOption.CREATE,
                StandardOpenOption.APPEND);
    }

    protected void writeCsvTime(String filename, String networkname, String analysis, int repetition, double mean)
            throws IOException {
        String directory = "src/main/java/org/networkcalculus/dnc/measurements/results/time";
        Files.createDirectories(Paths.get(directory));
        String fullPath = directory + "/" + filename;

        String line = String.format(Locale.US, "%s,new,%s,%d,%.9f%n", networkname, analysis, repetition, mean);

        Files.write(Paths.get(fullPath), line.getBytes(StandardCharsets.UTF_8), StandardOpenOption.CREATE,
                StandardOpenOption.APPEND);
    }

    protected void resetMeasurementFileTime(String filename) {
        String directory = "src/main/java/org/networkcalculus/dnc/measurements/results/time";
        String fullPath = directory + "/" + filename;
        try {
            Files.createDirectories(Paths.get(directory));
            Files.deleteIfExists(Paths.get(fullPath));
            System.out.println("Old CSV deleted (if it existed).");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    protected void resetMeasurementFileDelay(String filename) {
        String directory = "src/main/java/org/networkcalculus/dnc/measurements/results/delay";
        String fullPath = directory + "/" + filename;
        try {
            Files.createDirectories(Paths.get(directory));
            Files.deleteIfExists(Paths.get(fullPath));
            System.out.println("Old CSV deleted (if it existed).");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
