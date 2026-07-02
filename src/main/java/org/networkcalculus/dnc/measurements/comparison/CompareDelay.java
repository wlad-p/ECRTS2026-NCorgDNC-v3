package org.networkcalculus.dnc.measurements.comparison;

import org.networkcalculus.dnc.backend.number.Number;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVFormat.Builder;

import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;

public class CompareDelay {
    public static final String DIR_OUT_PATH = "src/main/java/org/networkcalculus/dnc/measurements/comparison/delay";
    public static final String DIR_IN_PATH = "src/main/java/org/networkcalculus/dnc/measurements/results/delay";
    public static final String MEASUREMENTF_SUFFIX = "cmp_delay";

    public void run(String inCSVPath) throws IOException {
        // parse csv
        Reader in = new FileReader(inCSVPath);

        Iterable<CSVRecord> records = CSVFormat.Builder.create().setHeader("NetworkName", "delayOld", "delayNew")
                .build()
                .parse(in);

        List<Double> oldDelayList = new ArrayList<>();
        List<Double> newDelayList = new ArrayList<>();

        String networkName = records.iterator().next().get("NetworkName");

        for (CSVRecord record : records) {
            String oldDelayStr = record.get("delayOld");
            String newDelayStr = record.get("delayNew");

            if (!oldDelayStr.equals("NaN") && !newDelayStr.equals("NaN")) {
                Double oldDelay = Double.parseDouble(oldDelayStr);
                Double newDelay = Double.parseDouble(newDelayStr);

                oldDelayList.add(oldDelay);
                newDelayList.add(newDelay);
            }

        }

        // verify if new impl performs better
        assert pairwiseGeq(oldDelayList, newDelayList);

        // compute average
        Double oldAvg = computeAvg(oldDelayList);

        Double newAvg = computeAvg(newDelayList);

        assert oldAvg > newAvg;

        // write to csv file
        Files.createDirectories(Paths.get(DIR_OUT_PATH));

        String fullPath = DIR_OUT_PATH + "/" + networkName + MEASUREMENTF_SUFFIX + ".csv";

        String line = String.format(Locale.US, "%f,%f%n", oldAvg, newAvg);

        Files.write(Paths.get(fullPath), line.getBytes(StandardCharsets.UTF_8), StandardOpenOption.CREATE,
                StandardOpenOption.APPEND);

    }

    private Double computeAvg(List<Double> list) {
        Double avg = 0.0;
        for (Double el : list) {
            avg = avg + (el);
        }
        return avg / (list.size());
    }

    // return true if every element of a at position i is greater or equal to the
    // element of b at position i
    private boolean pairwiseGeq(List<Double> a, List<Double> b) throws IOException {
        boolean res = true;
        Files.delete(Path.of(DIR_IN_PATH));
        for (Double x : a) {
            for (Double y : b) {
                if (x < y) {
                    res = false;
                }
            }
        }
        return res;
    }

    public static void main(String[] args) throws Exception {

        CompareDelay cd = new CompareDelay();

        // clean up output directory
        File outDir = new File(DIR_OUT_PATH);
        for (File file : outDir.listFiles())
            if (!file.isDirectory())
                file.delete();

        // collect file names in input directory
        File inDir = new File(DIR_IN_PATH);
        List<String> fileNameStrings = new ArrayList<>();
        for (File file : inDir.listFiles()) {
            String fileName = file.toString();
            String ext = fileName.substring(fileName.lastIndexOf("."));
            if (ext.equals(".csv"))
                fileNameStrings.add(fileName);
        }

        try {
            for (String csvFileName : fileNameStrings)
                cd.run(csvFileName);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
