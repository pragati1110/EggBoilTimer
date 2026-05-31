package com.pragati.eggboiltimer;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private TimerManager timerManager;
    private EggStage selectedStage;

    private Button btnSoft, btnMedium, btnHard;
    private TextView tvStageLabel, tvStageDesc, tvEggEmoji, tvTimer, tvTip;
    private ProgressBar progressBar;
    private Button btnStart, btnReset;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        timerManager = new TimerManager();

        btnSoft   = findViewById(R.id.btnSoft);
        btnMedium = findViewById(R.id.btnMedium);
        btnHard   = findViewById(R.id.btnHard);
        tvStageLabel = findViewById(R.id.tvStageLabel);
        tvStageDesc  = findViewById(R.id.tvStageDesc);
        tvEggEmoji   = findViewById(R.id.tvEggEmoji);
        tvTimer      = findViewById(R.id.tvTimer);
        tvTip        = findViewById(R.id.tvTip);
        progressBar  = findViewById(R.id.progressBar);
        btnStart     = findViewById(R.id.btnStart);
        btnReset     = findViewById(R.id.btnReset);

        btnSoft.setOnClickListener(v -> selectStage(EggStage.SOFT));
        btnMedium.setOnClickListener(v -> selectStage(EggStage.MEDIUM));
        btnHard.setOnClickListener(v -> selectStage(EggStage.HARD));
        btnStart.setOnClickListener(v -> startTimer());
        btnReset.setOnClickListener(v -> resetTimer());
    }

    private void selectStage(EggStage stage) {
        selectedStage = stage;
        tvStageLabel.setText(stage.label);
        tvStageDesc.setText(stage.description);
        tvTip.setText(stage.tip);
        tvTimer.setText(formatTime(stage.durationSeconds));
        tvEggEmoji.setText("🥚");
        progressBar.setProgress(0);
        btnStart.setEnabled(true);
        timerManager.cancel();
    }

    private void startTimer() {
        if (selectedStage == null) {
            Toast.makeText(this, "Please select an egg type first!", Toast.LENGTH_SHORT).show();
            return;
        }
        if (timerManager.isRunning()) return;

        btnStart.setEnabled(false);
        tvEggEmoji.setText("🍳");

        timerManager.start(selectedStage, new TimerManager.TimerCallback() {
            @Override
            public void onTick(long secondsRemaining, int progressPercent) {
                runOnUiThread(() -> {
                    tvTimer.setText(formatTime((int) secondsRemaining));
                    progressBar.setProgress(progressPercent);
                });
            }

            @Override
            public void onFinish() {
                runOnUiThread(() -> {
                    tvTimer.setText("Done! 🎉");
                    tvEggEmoji.setText("🍽️");
                    progressBar.setProgress(100);
                    Toast.makeText(MainActivity.this,
                            selectedStage.label + " egg is ready! " + selectedStage.tip,
                            Toast.LENGTH_LONG).show();
                    btnStart.setEnabled(true);
                });
            }
        });
    }

    private void resetTimer() {
        timerManager.cancel();
        if (selectedStage != null) {
            tvTimer.setText(formatTime(selectedStage.durationSeconds));
            tvEggEmoji.setText("🥚");
            progressBar.setProgress(0);
            btnStart.setEnabled(true);
        }
    }

    private String formatTime(int totalSeconds) {
        int minutes = totalSeconds / 60;
        int seconds = totalSeconds % 60;
        return String.format(Locale.getDefault(), "%02d:%02d", minutes, seconds);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        timerManager.cancel();
    }
}