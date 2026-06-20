package com.eggytimer.timer;

import javax.swing.Timer;
import java.util.ArrayList;
import java.util.List;

public class CountdownTimer {

    private static final int TICK_INTERVAL_MS = 1000;

    private int totalSeconds;
    private int remainingSeconds;
    private TimerState state;

    private final Timer swingTimer;
    private final List<TimerListener> listeners = new ArrayList<>();

    public CountdownTimer() {
        state = TimerState.IDLE;
        swingTimer = new Timer(TICK_INTERVAL_MS, event -> tick());
        swingTimer.setRepeats(true);
    }

    public void start(int seconds) {
        if (seconds <= 0) return;
        totalSeconds = seconds;
        remainingSeconds = seconds;
        state = TimerState.RUNNING;
        swingTimer.start();
    }

    public void pause() {
        if (state != TimerState.RUNNING) return;
        swingTimer.stop();
        state = TimerState.PAUSED;
        notifyTick();
    }

    public void resume() {
        if (state != TimerState.PAUSED) return;
        state = TimerState.RUNNING;
        swingTimer.start();
    }

    public void reset() {
        swingTimer.stop();
        state = TimerState.IDLE;
        remainingSeconds = 0;
        totalSeconds = 0;
        notifyTick();
    }

    private void tick() {
        remainingSeconds--;
        if (remainingSeconds <= 0) {
            remainingSeconds = 0;
            swingTimer.stop();
            state = TimerState.FINISHED;
            notifyFinish();
        } else {
            notifyTick();
        }
    }

    public void addListener(TimerListener listener) {
        listeners.add(listener);
    }

    private void notifyTick() {
        for (TimerListener listener : listeners) {
            listener.onTick(remainingSeconds, totalSeconds, state);
        }
    }

    private void notifyFinish() {
        for (TimerListener listener : listeners) {
            listener.onFinish();
        }
    }

    public int getRemainingSeconds()  { return remainingSeconds; }
    public int getTotalSeconds()      { return totalSeconds; }
    public TimerState getState()      { return state; }
    public boolean isRunning()        { return state == TimerState.RUNNING; }
    public boolean isPaused()         { return state == TimerState.PAUSED; }
    public boolean isIdle()           { return state == TimerState.IDLE; }
    public boolean isFinished()       { return state == TimerState.FINISHED; }
}