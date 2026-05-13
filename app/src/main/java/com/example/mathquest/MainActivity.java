package com.example.mathquest;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView titleText, subtitleText;
    Button lessonButton, quizButton, scoreButton, settingsButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        titleText = findViewById(R.id.titleText);
        subtitleText = findViewById(R.id.subtitleText);
        lessonButton = findViewById(R.id.lessonButton);
        quizButton = findViewById(R.id.quizButton);
        scoreButton = findViewById(R.id.scoreButton);
        settingsButton = findViewById(R.id.settingsButton);

        lessonButton.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, LessonActivity.class)));

        quizButton.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, QuizActivity.class)));

        scoreButton.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, ScoreActivity.class)));

        settingsButton.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, SettingsActivity.class)));
    }

    @Override
    protected void onResume() {
        super.onResume();

        SharedPreferences prefs = getSharedPreferences("MathQuestPrefs", MODE_PRIVATE);
        String language = prefs.getString("language", "en");

        if (language.equals("sq")) {
            subtitleText.setText("Mëso matematikë në një mënyrë të thjeshtë dhe argëtuese.");
            lessonButton.setText("Fillo mësimet");
            quizButton.setText("Bëj kuizin");
            scoreButton.setText("Shiko pikët");
            settingsButton.setText("Cilësimet");
        } else {
            subtitleText.setText("Learn math in a soft, fun, and interactive way.");
            lessonButton.setText("Start Lessons");
            quizButton.setText("Take Quiz");
            scoreButton.setText("View Scores");
            settingsButton.setText("Settings");
        }
    }
}