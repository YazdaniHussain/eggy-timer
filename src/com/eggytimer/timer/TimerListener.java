package com.eggytimer.timer;

public interface TimerListener {

    void onTick(int remainingSeconds, int totalSeconds, TimerState state);

    void onFinish();
}