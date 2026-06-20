package com.eggytimer.util;

public class TimeFormatter {

    private TimeFormatter() {}

    public static String format(int totalSeconds) {
        int minutes = totalSeconds / 60;
        int seconds = totalSeconds % 60;
        return String.format("%02d:%02d", minutes, seconds);
    }

    public static double getProgress(int remaining, int total) {
        if (total <= 0) return 0.0;
        return (double) remaining / total;
    }
}