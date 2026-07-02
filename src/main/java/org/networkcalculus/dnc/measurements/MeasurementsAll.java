package org.networkcalculus.dnc.measurements;

import java.util.ArrayList;

public class MeasurementsAll {

    public static void main(String[] args) throws Exception {
        int sampleSize = 40;
        int warmupSize = 25;

        // run time measurements
        System.out.println("--------------------------- Measurements 1 ---------------------------");
        Measurements1 measurements1 = new Measurements1();
        measurements1.runTime(sampleSize, warmupSize);

        System.out.println("--------------------------- Measurements 2 ---------------------------");
        Measurements2 measurements2 = new Measurements2();
        measurements2.run(sampleSize, warmupSize);

        System.out.println("--------------------------- Measurements 3 ---------------------------");
        Measurements3 measurements3 = new Measurements3();
        measurements3.run(sampleSize, warmupSize);

        System.out.println("--------------------------- Measurements 5 ---------------------------");
        Measurements5 measurements5 = new Measurements5();
        measurements5.run(sampleSize, warmupSize);

        System.out.println("--------------------------- Measurements 6 ---------------------------");
        Measurements6 measurements6 = new Measurements6();
        measurements6.run(sampleSize, warmupSize);

        System.out.println("--------------------------- Measurements 7 ---------------------------");
        Measurements7 measurements7 = new Measurements7();
        measurements7.run(sampleSize, warmupSize);

        System.out.println("--------------------------- Measurements 9 ---------------------------");
        Measurements9 measurements9 = new Measurements9();
        measurements9.run(sampleSize, warmupSize);

        System.out.println("--------------------------- Measurements 32 ---------------------------");
        Measurements32 measurements32 = new Measurements32();
        measurements32.run(sampleSize, warmupSize);


    }
}
