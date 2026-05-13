package com.example.mathquest;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ScoreActivity extends AppCompatActivity {

    TextView latestScoreText, bestScoreText, motivationText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_score);

        latestScoreText = findViewById(R.id.latestScoreText);
        bestScoreText = findViewById(R.id.bestScoreText);
        motivationText = findViewById(R.id.motivationText);

        SharedPreferences prefs = getSharedPreferences("MathQuestPrefs", MODE_PRIVATE);

        String language = prefs.getString("language", "en");

        int latest = prefs.getInt("latestScore", 0);
        int best = prefs.getInt("bestScore", 0);

        if (language.equals("sq")) {

            latestScoreText.setText("Pikët e fundit: " + latest + "/5");
            bestScoreText.setText("Pikët më të mira: " + best + "/5");

            if (best == 5) {
                motivationText.setText("Perfekt! Je shumë i/e mirë në matematikë.");
            }
            else if (best >= 3) {
                motivationText.setText("Shumë mirë! Vazhdo të praktikohesh.");
            }
            else {
                motivationText.setText("Vazhdo të mësosh. Mund të përmirësohesh!");
            }

        } else {

            latestScoreText.setText("Latest Score: " + latest + "/5");
            bestScoreText.setText("Best Score: " + best + "/5");

            if (best == 5) {
                motivationText.setText("Perfect! You are amazing at math.");
            }
            else if (best >= 3) {
                motivationText.setText("Great job! Keep practicing.");
            }
            else {
                motivationText.setText("Keep learning. You can improve!");
            }
        }
    }
}