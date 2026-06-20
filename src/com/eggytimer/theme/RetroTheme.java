package com.eggytimer.theme;

import java.awt.Color;
import java.awt.Font;

public class RetroTheme {

    private static boolean darkMode = false;

    public static void setDarkMode(boolean dark) {
        darkMode = dark;
    }

    public static boolean isDarkMode() {
        return darkMode;
    }

    public static Color getBackground() {
        return darkMode
            ? new Color(28, 25, 38)
            : new Color(255, 248, 232);
    }

    public static Color getCardBackground() {
        return darkMode
            ? new Color(40, 36, 54)
            : new Color(255, 241, 210);
    }

    public static Color getAccent() {
        return darkMode
            ? new Color(255, 196, 82)
            : new Color(255, 176, 46);
    }

    public static Color getAccentSecondary() {
        return darkMode
            ? new Color(255, 142, 128)
            : new Color(255, 107, 107);
    }

    public static Color getTextPrimary() {
        return darkMode
            ? new Color(255, 245, 220)
            : new Color(62, 40, 20);
    }

    public static Color getTextSecondary() {
        return darkMode
            ? new Color(180, 165, 140)
            : new Color(140, 100, 60);
    }

    public static Color getArcTrack() {
        return darkMode
            ? new Color(55, 50, 70)
            : new Color(230, 215, 185);
    }

    public static Color getArcFill() {
        return darkMode
            ? new Color(255, 196, 82)
            : new Color(255, 176, 46);
    }

    public static Color getButtonBackground() {
        return darkMode
            ? new Color(255, 196, 82)
            : new Color(255, 176, 46);
    }

    public static Color getButtonText() {
        return darkMode
            ? new Color(28, 25, 38)
            : new Color(62, 40, 20);
    }

    public static Color getButtonSecondary() {
        return darkMode
            ? new Color(55, 50, 70)
            : new Color(240, 220, 185);
    }

    public static Color getBorder() {
        return darkMode
            ? new Color(80, 70, 100)
            : new Color(200, 175, 130);
    }

    public static Color getPresetSelected() {
        return getAccent();
    }

    public static Color getPresetUnselected() {
        return getButtonSecondary();
    }

    public static Font getTimerFont() {
        return new Font("Courier New", Font.BOLD, 72);
    }

    public static Font getHeadingFont() {
        return new Font("Georgia", Font.BOLD, 16);
    }

    public static Font getBodyFont() {
        return new Font("Georgia", Font.PLAIN, 13);
    }

    public static Font getCaptionFont() {
        return new Font("Courier New", Font.PLAIN, 11);
    }

    public static Font getButtonFont() {
        return new Font("Georgia", Font.BOLD, 13);
    }

    public static Font getTitleFont() {
        return new Font("Georgia", Font.BOLD, 22);
    }
}