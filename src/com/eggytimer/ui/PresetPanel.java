package com.eggytimer.ui;

import com.eggytimer.theme.RetroTheme;
import com.eggytimer.timer.EggPreset;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

public class PresetPanel extends JPanel {

    private final Consumer<EggPreset> onPresetSelected;
    private final IntConsumer onCustomTimeSet;

    private final JButton[] presetButtons = new JButton[EggPreset.values().length];

    private EggPreset currentPreset = EggPreset.SOFT;

    private JPanel customPanel;
    private JSpinner minuteSpinner;
    private JSpinner secondSpinner;

    public PresetPanel(Consumer<EggPreset> onPresetSelected, IntConsumer onCustomTimeSet) {
        this.onPresetSelected = onPresetSelected;
        this.onCustomTimeSet  = onCustomTimeSet;
        buildUI();
    }

    private void buildUI() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(RetroTheme.getBackground());
        setAlignmentX(CENTER_ALIGNMENT);

        JLabel label = new JLabel("Choose your egg");
        label.setFont(RetroTheme.getBodyFont());
        label.setForeground(RetroTheme.getTextSecondary());
        label.setAlignmentX(CENTER_ALIGNMENT);
        add(label);

        add(Box.createVerticalStrut(8));

        JPanel buttonRow = new JPanel(new GridLayout(1, 4, 8, 0));
        buttonRow.setBackground(RetroTheme.getBackground());
        buttonRow.setMaximumSize(new Dimension(420, 80));

        EggPreset[] presets = EggPreset.values();
        for (int i = 0; i < presets.length; i++) {
            EggPreset preset = presets[i];
            JButton btn = buildPresetButton(preset);
            presetButtons[i] = btn;
            buttonRow.add(btn);
        }

        add(buttonRow);
        add(Box.createVerticalStrut(10));

        customPanel = buildCustomPanel();
        customPanel.setVisible(false);
        add(customPanel);

        selectPreset(EggPreset.SOFT);
    }

    private JButton buildPresetButton(EggPreset preset) {
        String emoji;
        switch (preset) {
            case SOFT:   emoji = "🥚"; break;
            case MEDIUM: emoji = "🍳"; break;
            case HARD:   emoji = "💪"; break;
            default:     emoji = "⏱️"; break;
        }

        String timeLabel;
        switch (preset) {
            case SOFT:   timeLabel = "4 min";  break;
            case MEDIUM: timeLabel = "7 min";  break;
            case HARD:   timeLabel = "12 min"; break;
            default:     timeLabel = "custom"; break;
        }

        String html = "<html><center>" + emoji + "<br>"
            + "<b style='font-size:10px'>" + preset.getDisplayName() + "</b><br>"
            + "<small style='color:gray'>" + timeLabel + "</small>"
            + "</center></html>";

        JButton btn = new JButton(html);
        btn.setFont(RetroTheme.getCaptionFont());
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setFocusPainted(false);
        btn.setPreferredSize(new Dimension(90, 72));

        styleButton(btn, false);

        btn.addActionListener(e -> selectPreset(preset));

        return btn;
    }

    private void styleButton(JButton btn, boolean selected) {
        if (selected) {
            btn.setBackground(RetroTheme.getPresetSelected());
            btn.setForeground(RetroTheme.getButtonText());
            btn.setBorder(new LineBorder(RetroTheme.getAccentSecondary(), 2, true));
        } else {
            btn.setBackground(RetroTheme.getPresetUnselected());
            btn.setForeground(RetroTheme.getTextPrimary());
            btn.setBorder(new LineBorder(RetroTheme.getBorder(), 1, true));
        }
        btn.setOpaque(true);
    }

    private void selectPreset(EggPreset preset) {
        currentPreset = preset;

        EggPreset[] presets = EggPreset.values();
        for (int i = 0; i < presets.length; i++) {
            styleButton(presetButtons[i], presets[i] == preset);
        }

        customPanel.setVisible(preset == EggPreset.CUSTOM);
        onPresetSelected.accept(preset);

        revalidate();
        repaint();
    }

    private JPanel buildCustomPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 4));
        panel.setBackground(RetroTheme.getBackground());
        panel.setMaximumSize(new Dimension(420, 50));

        JLabel customLabel = new JLabel("Set time:");
        customLabel.setFont(RetroTheme.getBodyFont());
        customLabel.setForeground(RetroTheme.getTextSecondary());
        panel.add(customLabel);

        minuteSpinner = new JSpinner(new SpinnerNumberModel(3, 0, 99, 1));
        secondSpinner = new JSpinner(new SpinnerNumberModel(0, 0, 59, 5));

        styleSpinner(minuteSpinner);
        styleSpinner(secondSpinner);

        JLabel minLabel = new JLabel("min");
        JLabel secLabel = new JLabel("sec");
        minLabel.setFont(RetroTheme.getCaptionFont());
        secLabel.setFont(RetroTheme.getCaptionFont());
        minLabel.setForeground(RetroTheme.getTextSecondary());
        secLabel.setForeground(RetroTheme.getTextSecondary());

        panel.add(minuteSpinner);
        panel.add(minLabel);
        panel.add(secondSpinner);
        panel.add(secLabel);

        javax.swing.event.ChangeListener change = e -> {
            int totalSec = (int) minuteSpinner.getValue() * 60
                         + (int) secondSpinner.getValue();
            onCustomTimeSet.accept(totalSec);
        };

        minuteSpinner.addChangeListener(change);
        secondSpinner.addChangeListener(change);

        return panel;
    }

    private void styleSpinner(JSpinner spinner) {
        spinner.setFont(RetroTheme.getBodyFont());
        spinner.setPreferredSize(new Dimension(60, 28));

        JSpinner.DefaultEditor editor = (JSpinner.DefaultEditor) spinner.getEditor();
        editor.getTextField().setBackground(RetroTheme.getCardBackground());
        editor.getTextField().setForeground(RetroTheme.getTextPrimary());
        editor.getTextField().setFont(RetroTheme.getBodyFont());
        editor.getTextField().setHorizontalAlignment(JTextField.CENTER);
    }
}