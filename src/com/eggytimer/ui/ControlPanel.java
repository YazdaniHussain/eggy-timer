package com.eggytimer.ui;

import com.eggytimer.theme.RetroTheme;
import com.eggytimer.timer.TimerState;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class ControlPanel extends JPanel {

    private final Runnable onStart;
    private final Runnable onPauseResume;
    private final Runnable onReset;

    private JButton startBtn;
    private JButton pauseResumeBtn;
    private JButton resetBtn;

    public ControlPanel(Runnable onStart, Runnable onPauseResume, Runnable onReset) {
        this.onStart       = onStart;
        this.onPauseResume = onPauseResume;
        this.onReset       = onReset;
        buildUI();
    }

    private void buildUI() {
        setLayout(new BorderLayout());
        setBackground(RetroTheme.getBackground());
        setBorder(new EmptyBorder(12, 0, 0, 0));

        startBtn = makeRoundedButton("▶  Start", true);
        startBtn.addActionListener(e -> onStart.run());
        add(startBtn, BorderLayout.CENTER);

        JPanel secondRow = new JPanel(new GridLayout(1, 2, 10, 0));
        secondRow.setBackground(RetroTheme.getBackground());
        secondRow.setBorder(new EmptyBorder(8, 0, 0, 0));

        pauseResumeBtn = makeRoundedButton("⏸  Pause", false);
        pauseResumeBtn.addActionListener(e -> onPauseResume.run());
        secondRow.add(pauseResumeBtn);

        resetBtn = makeRoundedButton("↺  Reset", false);
        resetBtn.addActionListener(e -> onReset.run());
        secondRow.add(resetBtn);

        add(secondRow, BorderLayout.SOUTH);

        update(TimerState.IDLE);
    }

    public void update(TimerState state) {
        switch (state) {
            case IDLE:
                setButtonEnabled(startBtn,       true,  true);
                setButtonEnabled(pauseResumeBtn, false, false);
                setButtonEnabled(resetBtn,       false, false);
                pauseResumeBtn.setText("⏸  Pause");
                break;
            case RUNNING:
                setButtonEnabled(startBtn,       false, true);
                setButtonEnabled(pauseResumeBtn, true,  false);
                setButtonEnabled(resetBtn,       true,  false);
                pauseResumeBtn.setText("⏸  Pause");
                break;
            case PAUSED:
                setButtonEnabled(startBtn,       false, true);
                setButtonEnabled(pauseResumeBtn, true,  false);
                setButtonEnabled(resetBtn,       true,  false);
                pauseResumeBtn.setText("▶  Resume");
                break;
            case FINISHED:
                setButtonEnabled(startBtn,       false, true);
                setButtonEnabled(pauseResumeBtn, false, false);
                setButtonEnabled(resetBtn,       true,  false);
                pauseResumeBtn.setText("⏸  Pause");
                break;
        }
    }

    private void setButtonEnabled(JButton btn, boolean enabled, boolean primary) {
        btn.setEnabled(enabled);
        if (!enabled) {
            btn.setBackground(RetroTheme.getButtonSecondary());
            btn.setForeground(RetroTheme.getTextSecondary());
        } else if (primary) {
            btn.setBackground(RetroTheme.getButtonBackground());
            btn.setForeground(RetroTheme.getButtonText());
        } else {
            btn.setBackground(RetroTheme.getButtonSecondary());
            btn.setForeground(RetroTheme.getTextPrimary());
        }
    }

    private JButton makeRoundedButton(String text, boolean primary) {
        JButton btn = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 16, 16);
                g2.setColor(RetroTheme.getBorder());
                g2.setStroke(new BasicStroke(1.5f));
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 16, 16);
                g2.dispose();
                super.paintComponent(g);
            }

            @Override
            protected void paintBorder(Graphics g) {}
        };

        btn.setFont(RetroTheme.getButtonFont());
        btn.setPreferredSize(new Dimension(0, 46));
        btn.setOpaque(false);
        btn.setContentAreaFilled(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        if (primary) {
            btn.setBackground(RetroTheme.getButtonBackground());
            btn.setForeground(RetroTheme.getButtonText());
        } else {
            btn.setBackground(RetroTheme.getButtonSecondary());
            btn.setForeground(RetroTheme.getTextPrimary());
        }

        return btn;
    }
}