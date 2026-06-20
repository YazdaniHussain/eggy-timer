package com.eggytimer.ui;

import com.eggytimer.theme.RetroTheme;
import com.eggytimer.timer.CountdownTimer;

import javax.swing.*;
import javax.imageio.ImageIO;
import java.awt.*;
import java.io.IOException;

public class EggyTimerApp {

    private JFrame frame;
    private final CountdownTimer countdownTimer;
    private MainPanel mainPanel;

    public EggyTimerApp() {
        countdownTimer = new CountdownTimer();
    }

    public void show() {
        frame = new JFrame("Eggy Timer");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setMinimumSize(new Dimension(400, 620));
        frame.setPreferredSize(new Dimension(440, 680));

        // Load icon from resources
        try {
            Image icon = ImageIO.read(
                getClass().getResourceAsStream(
                    "/com/eggytimer/resources/icon.png")
            );
            frame.setIconImage(icon);
        } catch (IOException e) {
            System.err.println("Could not load icon: " + e.getMessage());
        }

        buildMainPanel();

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void buildMainPanel() {
        mainPanel = new MainPanel(countdownTimer, this::toggleTheme);
        frame.setContentPane(mainPanel);
        frame.pack();
    }

    public void toggleTheme() {
        boolean wasRunning = countdownTimer.isRunning();
        if (wasRunning) countdownTimer.pause();

        RetroTheme.setDarkMode(!RetroTheme.isDarkMode());

        buildMainPanel();
        frame.repaint();

        if (wasRunning) countdownTimer.resume();
    }
}