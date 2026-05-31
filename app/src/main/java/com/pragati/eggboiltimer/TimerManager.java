package com.pragati.eggboiltimer;

import android.os.CountDownTimer;

public class TimerManager {

    public interface TimerCallback {
        void onTick(long secondsRemaining, int progressPercent);
        void onFinish();
    }

    private CountDownTimer countDownTimer;
    private boolean isRunning = false;

    public void start(EggStage stage, TimerCallback callback) {
        cancel();
        long totalMillis = stage.durationSeconds * 1000L;

        countDownTimer = new CountDownTimer(totalMillis, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                long secondsLeft = millisUntilFinished / 1000;
                long elapsed = totalMillis - millisUntilFinished;
                int percent = (int) ((elapsed * 100) / totalMillis);
                callback.onTick(secondsLeft, percent);
            }

            @Override
            public void onFinish() {
                isRunning = false;
                callback.onFinish();
            }
        };

        countDownTimer.start();
        isRunning = true;
    }

    public void cancel() {
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        isRunning = false;
    }

    public boolean isRunning() {
        return isRunning;
    }
}