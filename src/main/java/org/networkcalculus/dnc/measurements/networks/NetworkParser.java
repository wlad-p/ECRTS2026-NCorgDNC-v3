package org.networkcalculus.dnc.measurements.networks;

import org.apache.commons.math3.util.Pair;
import org.networkcalculus.dnc.backend.Curve;
import org.networkcalculus.dnc.backend.CurveFactory;
import org.networkcalculus.dnc.backend.number.Number;

public class NetworkParser {

    public static boolean linear = true;


    public static Curve parseOldCurve(String s) throws InterruptedException {

//        boolean linear = false;

        s = s.trim();

        if (s.startsWith("MSC")) {
            return CurveFactory.createDelayedInfiniteBurst(Number.ZERO);
        }

        if (s.startsWith("SC")) {
            Number rate = extractRate(s);
            if(rate.eq(Number.ZERO))
                return CurveFactory.createPeakRate(Number.ZERO);
            Curve peakRate = CurveFactory.createPeakRate(rate);
            if(linear)
                return peakRate;
            return CurveFactory.createTDMAfromPeakRate(peakRate);
        }

        if (s.startsWith("AC")) {
            Pair<Number, Number> br = extractBurstAndRate(s);
            Curve tb = CurveFactory.createTokenBucket(br.getSecond(), br.getFirst());
            if(linear)
                return tb;
            return CurveFactory.createStepFunctionFromTB(tb);
        }
        throw new IllegalArgumentException("Unknown curve type: " + s);
    }

    private static Number extractRate(String s) {
        if (s.startsWith("SC") || s.startsWith("AC")) {
            s = s.substring(2);
        }
        else if (s.startsWith("MSC")) {
            s = s.substring(3);
        }
        s = s.substring(1, s.length() - 1).trim();

        int commaIndex = s.lastIndexOf(',');
        if (commaIndex < 0) {
            throw new IllegalArgumentException("Cannot extract rate from: " + s);
        }
        String rateStr = s.substring(commaIndex + 1).trim();
        double rate = Double.parseDouble(rateStr);
        return new Number(rate);
    }
    private static Pair<Number, Number> extractBurstAndRate(String s) {
        if (s.startsWith("AC")) {
            s = s.substring(2);
        }
        s = s.substring(1, s.length() - 1).trim();

        String[] segs = s.split(";");
        if (segs.length < 2) {
            throw new IllegalArgumentException("Arrival curve must have at least 2 segments: " + s);
        }
        String seg = segs[1].trim();

        if (seg.startsWith("!")) {
            seg = seg.substring(1);
        }
        int closeParen = seg.indexOf(')');
        if (closeParen < 0) {
            throw new IllegalArgumentException("Invalid segment: " + seg);
        }
        String xy = seg.substring(1, closeParen);
        String[] parts = xy.split(",");
        if (parts.length != 2) {
            throw new IllegalArgumentException("Invalid (x,y) in segment: " + seg);
        }
        double burst = Double.parseDouble(parts[1].trim());

        String rateStr = seg.substring(closeParen + 2).trim();
        double rate = Double.parseDouble(rateStr);

        return new Pair<>(new Number(burst), new Number(rate));
    }

}
