package com.eggytimer;

import com.eggytimer.ui.EggyTimerApp;
import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            EggyTimerApp app = new EggyTimerApp();
            app.show();
        });
    }
}