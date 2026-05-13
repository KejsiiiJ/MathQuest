package com.example.mathquest;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Switch;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SettingsActivity extends AppCompatActivity {

    Switch soundSwitch;
    TextView settingsTitle, settingsStatusText, languageLabel, languageStatusText;
    Button englishButton, albanianButton;

    SharedPreferences prefs;
    boolean soundEnabled;
    String language;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        settingsTitle = findViewById(R.id.settingsTitle);
        soundSwitch = findViewById(R.id.soundSwitch);
        settingsStatusText = findViewById(R.id.settingsStatusText);
        languageLabel = findViewById(R.id.languageLabel);
        languageStatusText = findViewById(R.id.languageStatusText);
        englishButton = findViewById(R.id.englishButton);
        albanianButton = findViewById(R.id.albanianButton);

        prefs = getSharedPreferences("MathQuestPrefs", MODE_PRIVATE);

        soundEnabled = prefs.getBoolean("soundEnabled", true);
        language = prefs.getString("language", "en");

        soundSwitch.setChecked(soundEnabled);
        updateLanguage();

        soundSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            prefs.edit().putBoolean("soundEnabled", isChecked).apply();
            soundEnabled = isChecked;
            updateLanguage();
        });

        englishButton.setOnClickListener(v -> {
            prefs.edit().putString("language", "en").apply();
            language = "en";
            updateLanguage();
        });

        albanianButton.setOnClickListener(v -> {
            prefs.edit().putString("language", "sq").apply();
            language = "sq";
            updateLanguage();
        });
    }

    private void updateLanguage() {
        if (language.equals("sq")) {
            settingsTitle.setText("Cilësimet");
            soundSwitch.setText("Aktivizo leximin me zë");
            languageLabel.setText("Gjuha");
            englishButton.setText("Anglisht");
            albanianButton.setText("Shqip");
            languageStatusText.setText("Gjuha aktuale: Shqip");

            if (soundEnabled) {
                settingsStatusText.setText("Leximi me zë është i aktivizuar.");
            } else {
                settingsStatusText.setText("Leximi me zë është i çaktivizuar.");
            }
        } else {
            settingsTitle.setText("Settings");
            soundSwitch.setText("Enable Text-to-Speech");
            languageLabel.setText("Language");
            englishButton.setText("English");
            albanianButton.setText("Albanian");
            languageStatusText.setText("Current language: English");

            if (soundEnabled) {
                settingsStatusText.setText("Text-to-Speech is enabled.");
            } else {
                settingsStatusText.setText("Text-to-Speech is disabled.");
            }
        }
    }
}