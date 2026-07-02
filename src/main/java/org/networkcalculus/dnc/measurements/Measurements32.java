package org.networkcalculus.dnc.measurements;

import org.networkcalculus.dnc.AnalysisConfig;
import org.networkcalculus.dnc.measurements.networks.Network32;
import org.networkcalculus.dnc.measurements.networks.NetworkParser;
import org.networkcalculus.dnc.network.server_graph.ServerGraph;

import java.util.ArrayList;

public class Measurements32 extends AbstractNetworkMeasurementTime {

    private final Network32 network = new Network32();

    public void run(int sampleSize, int warmupSize) throws InterruptedException {
        String networkName = "Network32";
        String filename = networkName + "_new.csv";

        resetMeasurementFileTime(filename);

        AnalysisConfig config = new AnalysisConfig();
        config.enforceMultiplexing(AnalysisConfig.MultiplexingEnforcement.GLOBAL_ARBITRARY);

        for (int i = 0; i < warmupSize; i++) {
            try {
                ServerGraph sgTfa = network.createServerGraph();
                measureTFA(sgTfa, config);
                ServerGraph sgSfa = network.createServerGraph();
                measureTimeSFA(sgSfa, config);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        System.out.println("Warm-up completed.");


        for (int rep = 1; rep <= sampleSize; rep++) {
            try {

                // TFA
                ServerGraph sg1 = network.createServerGraph();
                double tfaMean = measureTFA(sg1, config);
                writeCsvTime(filename, networkName, "TFA", rep, tfaMean);

                // SFA
                ServerGraph sg2 = network.createServerGraph();
                double sfaMean = measureTimeSFA(sg2, config);
                writeCsvTime(filename, networkName, "SFA", rep, sfaMean);

                System.out.println("Repetition " + rep + " completed.");

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void runDelay() throws Exception {
        String networkName = "Network32";
        String filename = networkName + "_delay.csv";

        resetMeasurementFileDelay(filename);

        AnalysisConfig config = new AnalysisConfig();
        config.enforceMultiplexing(AnalysisConfig.MultiplexingEnforcement.GLOBAL_ARBITRARY);

        NetworkParser.linear = true;
        network.sg = network.createServerGraph();
        ArrayList<Double> delaysOld = measureDelaysSFA(network.sg, config);

        System.out.println("Start complex curves");

        NetworkParser.linear = false;
        network.sg = network.createServerGraph();
        ArrayList<Double> delaysNew = measureDelaysSFA(network.sg, config);

        assert delaysOld.size() == delaysNew.size();

        for (int i = 0; i < delaysOld.size(); i++) {
            writeCsvDelay(filename, networkName, delaysOld.get(i), delaysNew.get(i));
        }

    }

    public static void main(String[] args) throws Exception {
        int sampleSize = 40;
        int warmupSize = 25;
        Measurements32 m = new Measurements32();
        m.run(sampleSize, warmupSize);
        m.runDelay();
    }
}
