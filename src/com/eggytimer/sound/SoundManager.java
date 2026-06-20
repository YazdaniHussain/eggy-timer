package com.eggytimer.sound;

import javax.sound.sampled.*;
import java.io.IOException;

public class SoundManager {

    private static boolean soundEnabled = true;

    public static void setSoundEnabled(boolean enabled) {
        soundEnabled = enabled;
    }

    public static boolean isSoundEnabled() {
        return soundEnabled;
    }

    public static void playFinishSound() {
        if (!soundEnabled) return;

        new Thread(() -> {
            try {
                AudioInputStream audioStream = AudioSystem
                    .getAudioInputStream(
                        SoundManager.class.getResourceAsStream(
                            "/com/eggytimer/resources/finish.wav")
                    );

                Clip clip = AudioSystem.getClip();
                clip.open(audioStream);
                clip.setFramePosition(0);
                clip.start();

                Thread.sleep(clip.getMicrosecondLength() / 1000);
                clip.close();
                audioStream.close();

            } catch (UnsupportedAudioFileException e) {
                System.err.println("Unsupported audio format: " + e.getMessage());
            } catch (LineUnavailableException e) {
                System.err.println("Audio line unavailable: " + e.getMessage());
            } catch (IOException e) {
                System.err.println("Could not read sound file: " + e.getMessage());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }).start();
    }
}