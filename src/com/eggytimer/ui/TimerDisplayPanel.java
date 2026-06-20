package com.eggytimer.ui;

import com.eggytimer.theme.RetroTheme;
import com.eggytimer.timer.TimerState;
import com.eggytimer.util.TimeFormatter;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;

public class TimerDisplayPanel extends JPanel {

    private int remainingSeconds = 0;
    private int totalSeconds     = 0;
    private TimerState state     = TimerState.IDLE;

    private Font arcadeFont;

    public TimerDisplayPanel() {
        setBackground(RetroTheme.getBackground());
        setOpaque(true);
        setPreferredSize(new Dimension(340, 140));
        setMaximumSize(new Dimension(Integer.MAX_VALUE, 140));
        setAlignmentX(CENTER_ALIGNMENT);
        loadFont();
    }

    private void loadFont() {
        try {
            arcadeFont = Font.createFont(
                Font.TRUETYPE_FONT,
                getClass().getResourceAsStream(
                    "/com/eggytimer/resources/ka1.ttf")
            );
            GraphicsEnvironment ge = GraphicsEnvironment
                .getLocalGraphicsEnvironment();
            ge.registerFont(arcadeFont);
        } catch (FontFormatException | IOException e) {
            System.err.println("Could not load font: " + e.getMessage());
            arcadeFont = new Font("Courier New", Font.BOLD, 12);
        }
    }

    public void showIdle(int seconds) {
        this.remainingSeconds = seconds;
        this.totalSeconds     = seconds;
        this.state            = TimerState.IDLE;
        repaint();
    }

    public void update(int remaining, int total, TimerState state) {
        this.remainingSeconds = remaining;
        this.totalSeconds     = total;
        this.state            = state;
        repaint();
    }

    public void showFinished() {
        this.remainingSeconds = 0;
        this.state            = TimerState.FINISHED;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
            RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
            RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        int width  = getWidth();
        int height = getHeight();

        String timeText;
        Font timeFont;
        Color timeColor;

        if (state == TimerState.FINISHED) {
            timeText  = "DONE!";
            timeFont  = arcadeFont.deriveFont(Font.PLAIN, 60f);
            timeColor = RetroTheme.getAccentSecondary();
        } else {
            timeText  = TimeFormatter.format(remainingSeconds);
            timeFont  = arcadeFont.deriveFont(Font.PLAIN, 80f);
            timeColor = state == TimerState.PAUSED
                ? RetroTheme.getTextSecondary()
                : RetroTheme.getTextPrimary();
        }

        g2.setFont(timeFont);
        g2.setColor(timeColor);
        FontMetrics fm = g2.getFontMetrics();
        int textX = (width  - fm.stringWidth(timeText)) / 2;
        int textY = (height / 2) + (fm.getAscent() / 2) - 10;
        g2.drawString(timeText, textX, textY);

        String stateLabel;
        switch (state) {
            case RUNNING:  stateLabel = "boiling...";         break;
            case PAUSED:   stateLabel = "paused";             break;
            case FINISHED: stateLabel = "ready!";             break;
            default:       stateLabel = "tap start to begin"; break;
        }

        g2.setFont(arcadeFont.deriveFont(Font.PLAIN, 11f));
        g2.setColor(RetroTheme.getTextSecondary());
        FontMetrics labelFm = g2.getFontMetrics();
        int labelX = (width - labelFm.stringWidth(stateLabel)) / 2;
        int labelY = textY + 28;
        g2.drawString(stateLabel, labelX, labelY);
    }
}