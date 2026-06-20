package com.eggytimer.ui;

import com.eggytimer.theme.RetroTheme;
import com.eggytimer.timer.TimerState;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;

public class EggMascotPanel extends JPanel {

    private TimerState state = TimerState.IDLE;
    private BufferedImage eggImage;

    private int bounceOffset    = 0;
    private int bounceDirection = 1;
    private int bounceCounter   = 0;

    private static final int IMG_SIZE = 100;

    public EggMascotPanel() {
        setBackground(RetroTheme.getBackground());
        setOpaque(true);
        setPreferredSize(new Dimension(160, 120));
        setMaximumSize(new Dimension(Integer.MAX_VALUE, 120));
        setAlignmentX(CENTER_ALIGNMENT);
        loadImage();
    }

    private void loadImage() {
        try {
            eggImage = ImageIO.read(
                getClass().getResourceAsStream(
                    "/com/eggytimer/resources/egg.png")
            );
        } catch (IOException e) {
            System.err.println("Could not load egg image: " + e.getMessage());
        }
    }

    public void update(int remaining, int total, TimerState state) {
        this.state = state;

        if (state == TimerState.RUNNING) {
            bounceCounter++;
            if (bounceCounter % 3 == 0) {
                bounceOffset += bounceDirection;
                if (Math.abs(bounceOffset) >= 4) {
                    bounceDirection *= -1;
                }
            }
        } else {
            bounceOffset = 0;
        }
        repaint();
    }

    public void reset() {
        state         = TimerState.IDLE;
        bounceOffset  = 0;
        bounceCounter = 0;
        repaint();
    }

    public void showFinished() {
        state = TimerState.FINISHED;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (eggImage == null) return;

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
            RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION,
            RenderingHints.VALUE_INTERPOLATION_BICUBIC);

        int cx   = getWidth()  / 2;
        int cy   = getHeight() / 2;
        int imgX = cx - IMG_SIZE / 2;
        int imgY = cy - IMG_SIZE / 2 + bounceOffset;

        if (state == TimerState.FINISHED) {
            g2.drawImage(eggImage, imgX, imgY, IMG_SIZE, IMG_SIZE, null);
            g2.setColor(new Color(255, 200, 50, 80));
            g2.fillOval(imgX, imgY, IMG_SIZE, IMG_SIZE);
        } else if (state == TimerState.PAUSED) {
            AlphaComposite faded = AlphaComposite
                .getInstance(AlphaComposite.SRC_OVER, 0.5f);
            g2.setComposite(faded);
            g2.drawImage(eggImage, imgX, imgY, IMG_SIZE, IMG_SIZE, null);
            g2.setComposite(AlphaComposite
                .getInstance(AlphaComposite.SRC_OVER, 1f));
        } else {
            g2.drawImage(eggImage, imgX, imgY, IMG_SIZE, IMG_SIZE, null);
        }

        if (state == TimerState.FINISHED) {
            drawStars(g2, cx, imgY);
        }
    }

    private void drawStars(Graphics2D g2, int cx, int eggTop) {
        g2.setColor(RetroTheme.getAccent());
        int[][] stars = {
            {cx - 55, eggTop + 10},
            {cx + 48, eggTop + 10},
            {cx - 40, eggTop - 10},
            {cx + 33, eggTop - 10}
        };
        for (int[] s : stars) {
            drawStar(g2, s[0], s[1], 6);
        }
    }

    private void drawStar(Graphics2D g2, int cx, int cy, int r) {
        g2.setStroke(new BasicStroke(1.5f,
            BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g2.drawLine(cx - r, cy,       cx + r, cy);
        g2.drawLine(cx,     cy - r,   cx,     cy + r);
        g2.drawLine(cx - r/2, cy - r/2, cx + r/2, cy + r/2);
        g2.drawLine(cx + r/2, cy - r/2, cx - r/2, cy + r/2);
    }
}