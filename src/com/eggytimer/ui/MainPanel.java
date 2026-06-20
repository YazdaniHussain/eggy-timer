package com.eggytimer.ui;

import com.eggytimer.theme.RetroTheme;
import com.eggytimer.timer.CountdownTimer;
import com.eggytimer.timer.EggPreset;
import com.eggytimer.timer.TimerListener;
import com.eggytimer.timer.TimerState;
import com.eggytimer.sound.SoundManager;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class MainPanel extends JPanel implements TimerListener {

    private final CountdownTimer timer;
    private final Runnable themeToggleCallback;

    private TimerDisplayPanel timerDisplay;
    private PresetPanel presetPanel;
    private ControlPanel controlPanel;
    private EggMascotPanel mascotPanel;

    private EggPreset selectedPreset = EggPreset.SOFT;
    private int customSeconds = 3 * 60;

    public MainPanel(CountdownTimer timer, Runnable themeToggleCallback) {
        this.timer = timer;
        this.themeToggleCallback = themeToggleCallback;
        timer.addListener(this);
        buildUI();
    }

    private void buildUI() {
        setLayout(new BorderLayout());
        setBackground(RetroTheme.getBackground());
        setBorder(new EmptyBorder(16, 20, 20, 20));

        add(buildHeader(), BorderLayout.NORTH);

        JPanel centre = new JPanel();
        centre.setLayout(new BoxLayout(centre, BoxLayout.Y_AXIS));
        centre.setBackground(RetroTheme.getBackground());
        centre.setBorder(new EmptyBorder(8, 0, 8, 0));
        
        mascotPanel = new EggMascotPanel();
        centre.add(mascotPanel);
        centre.add(Box.createVerticalStrut(12));

        timerDisplay = new TimerDisplayPanel();
        centre.add(timerDisplay);
        centre.add(Box.createVerticalStrut(16));

        presetPanel = new PresetPanel(
            this::onPresetSelected,
            this::onCustomTimeSet
        );
        centre.add(presetPanel);

        add(centre, BorderLayout.CENTER);

        controlPanel = new ControlPanel(
            this::onStart,
            this::onPauseResume,
            this::onReset
        );
        add(controlPanel, BorderLayout.SOUTH);

        timerDisplay.showIdle(EggPreset.SOFT.getSeconds());
    }

    private JPanel buildHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(RetroTheme.getBackground());
        header.setBorder(new EmptyBorder(0, 0, 12, 0));

        JLabel title = new JLabel("Eggy Timer");
        title.setFont(RetroTheme.getTitleFont());
        title.setForeground(RetroTheme.getTextPrimary());
        header.add(title, BorderLayout.WEST);

        JPanel rightControls = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        rightControls.setBackground(RetroTheme.getBackground());

        JButton soundBtn = makeIconButton(
            SoundManager.isSoundEnabled() ? "Sound ON" : "Sound OFF",
            "Toggle sound"
        );
        soundBtn.addActionListener(e -> {
            SoundManager.setSoundEnabled(!SoundManager.isSoundEnabled());
            soundBtn.setText(SoundManager.isSoundEnabled() ? "Sound ON" : "Sound OFF");
        });
        rightControls.add(soundBtn);

        JButton themeBtn = makeIconButton(
            RetroTheme.isDarkMode() ? "Light" : "Dark",
            "Toggle theme"
        );
        themeBtn.addActionListener(e -> themeToggleCallback.run());
        rightControls.add(themeBtn);

        header.add(rightControls, BorderLayout.EAST);
        return header;
    }

    @Override
    public void onTick(int remaining, int total, TimerState state) {
        if (timerDisplay != null) timerDisplay.update(remaining, total, state);
        if (controlPanel != null) controlPanel.update(state);
        if (mascotPanel != null) mascotPanel.update(remaining, total, state);
    }

    @Override
    public void onFinish() {
        if (timerDisplay != null) timerDisplay.showFinished();
        if (controlPanel != null) controlPanel.update(TimerState.FINISHED);
        if (mascotPanel != null) mascotPanel.showFinished();
        SoundManager.playFinishSound();
        showFinishedDialog();
    }

    private void onPresetSelected(EggPreset preset) {
        selectedPreset = preset;
        if (!timer.isIdle() && !timer.isFinished()) {
            timer.reset();
        }
        int seconds = preset == EggPreset.CUSTOM
            ? customSeconds
            : preset.getSeconds();
        if (timerDisplay != null) timerDisplay.showIdle(seconds);
        if (controlPanel != null) controlPanel.update(TimerState.IDLE);
        if (mascotPanel != null) mascotPanel.reset();

    }

    private void onCustomTimeSet(int seconds) {
        customSeconds = seconds;
        if (selectedPreset == EggPreset.CUSTOM) {
            if (timerDisplay != null) timerDisplay.showIdle(seconds);
        }
    }

    private void onStart() {
        int seconds = selectedPreset == EggPreset.CUSTOM
            ? customSeconds
            : selectedPreset.getSeconds();
        if (seconds <= 0) return;
        if (timer.isFinished() || timer.isIdle()) {
            timer.start(seconds);
        }
    }

    private void onPauseResume() {
        if (timer.isRunning()) {
            timer.pause();
        } else if (timer.isPaused()) {
            timer.resume();
        }
    }

    private void onReset() {
        timer.reset();
        int seconds = selectedPreset == EggPreset.CUSTOM
            ? customSeconds
            : selectedPreset.getSeconds();
        if (timerDisplay != null) timerDisplay.showIdle(seconds);
        if (controlPanel != null) controlPanel.update(TimerState.IDLE);
        if (mascotPanel != null) mascotPanel.reset();
    }

    private JButton makeIconButton(String text, String tooltip) {
        JButton btn = new JButton(text);
        btn.setFont(RetroTheme.getCaptionFont());
        btn.setToolTipText(tooltip);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private void showFinishedDialog() {
        String message = selectedPreset == EggPreset.CUSTOM
            ? "Your egg is ready!"
            : selectedPreset.getDisplayName() + " egg is done!\n"
                + selectedPreset.getDescription();

        JOptionPane.showMessageDialog(
            this,
            message,
            "Eggy Timer - Done!",
            JOptionPane.INFORMATION_MESSAGE
        );
    }
}