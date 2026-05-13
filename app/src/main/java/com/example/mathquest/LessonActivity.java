package com.example.mathquest;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Locale;

public class LessonActivity extends AppCompatActivity {

    TextView lessonTitle, lessonText;
    Button percentageButton, fractionButton, algebraButton, geometryButton, readButton;
    TextToSpeech textToSpeech;

    String language;
    boolean soundEnabled = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lesson);

        lessonTitle = findViewById(R.id.lessonTitle);
        lessonText = findViewById(R.id.lessonText);
        percentageButton = findViewById(R.id.percentageButton);
        fractionButton = findViewById(R.id.fractionButton);
        algebraButton = findViewById(R.id.algebraButton);
        geometryButton = findViewById(R.id.geometryButton);
        readButton = findViewById(R.id.readButton);

        SharedPreferences prefs = getSharedPreferences("MathQuestPrefs", MODE_PRIVATE);
        language = prefs.getString("language", "en");
        soundEnabled = prefs.getBoolean("soundEnabled", true);

        textToSpeech = new TextToSpeech(this, status -> {
            if (status == TextToSpeech.SUCCESS) {
                if (language.equals("sq")) {
                    textToSpeech.setLanguage(new Locale("sq", "AL"));
                } else {
                    textToSpeech.setLanguage(Locale.ENGLISH);
                }
            }
        });

        updatePageLanguage();

        percentageButton.setOnClickListener(v -> {
            if (language.equals("sq")) {
                showLesson(
                        "Përqindjet",
                        "Përqindja tregon një pjesë nga 100. Për shembull, 50% do të thotë 50 nga 100. Përqindjet përdoren për ulje çmimesh, nota, statistika dhe krahasime."
                );
            } else {
                showLesson(
                        "Percentages",
                        "A percentage means a part out of 100. For example, 50% means 50 out of 100. Percentages are useful for discounts, grades, statistics, and comparing values."
                );
            }
        });

        fractionButton.setOnClickListener(v -> {
            if (language.equals("sq")) {
                showLesson(
                        "Thyesat",
                        "Thyesa tregon një pjesë të një tërësie. Numri sipër quhet numërues, ndërsa numri poshtë quhet emërues. Për shembull, 1/2 do të thotë një pjesë nga dy pjesë të barabarta."
                );
            } else {
                showLesson(
                        "Fractions",
                        "A fraction shows part of a whole. The top number is the numerator and the bottom number is the denominator. For example, 1/2 means one part out of two equal parts."
                );
            }
        });

        algebraButton.setOnClickListener(v -> {
            if (language.equals("sq")) {
                showLesson(
                        "Algjebra",
                        "Algjebra përdor shkronja për të përfaqësuar vlera të panjohura. Për shembull, x + 5 = 10 do të thotë se x është 5, sepse 5 + 5 = 10."
                );
            } else {
                showLesson(
                        "Algebra",
                        "Algebra uses letters to represent unknown values. For example, x + 5 = 10 means x is equal to 5 because 5 + 5 = 10."
                );
            }
        });

        geometryButton.setOnClickListener(v -> {
            if (language.equals("sq")) {
                showLesson(
                        "Gjeometria",
                        "Gjeometria është studimi i formave, madhësive dhe hapësirës. Një trekëndësh ka 3 brinjë, një katror ka 4 brinjë të barabarta, dhe sipërfaqja e drejtkëndëshit gjendet duke shumëzuar gjatësinë me gjerësinë."
                );
            } else {
                showLesson(
                        "Geometry",
                        "Geometry is the study of shapes, sizes, and space. A triangle has 3 sides, a square has 4 equal sides, and the area of a rectangle is length multiplied by width."
                );
            }
        });

        readButton.setOnClickListener(v -> {
            if (soundEnabled) {
                String text = lessonTitle.getText().toString() + ". " + lessonText.getText().toString();
                textToSpeech.speak(text, TextToSpeech.QUEUE_FLUSH, null, null);
            } else {
                if (language.equals("sq")) {
                    lessonText.setText("Leximi me zë është i çaktivizuar. Aktivizoje te Cilësimet.");
                } else {
                    lessonText.setText("Text-to-Speech is disabled. Turn it on in Settings.");
                }
            }
        });
    }

    private void updatePageLanguage() {
        if (language.equals("sq")) {
            lessonTitle.setText("Zgjidh një mësim");
            lessonText.setText("Zgjidh një temë më poshtë për të filluar mësimin.");
            percentageButton.setText("Përqindjet");
            fractionButton.setText("Thyesat");
            algebraButton.setText("Algjebra");
            geometryButton.setText("Gjeometria");
            readButton.setText("Lexo mësimin me zë");
        } else {
            lessonTitle.setText("Choose a Lesson");
            lessonText.setText("Select a topic below to start learning.");
            percentageButton.setText("Percentages");
            fractionButton.setText("Fractions");
            algebraButton.setText("Algebra");
            geometryButton.setText("Geometry");
            readButton.setText("Read Lesson Aloud");
        }
    }

    private void showLesson(String title, String text) {
        lessonTitle.setText(title);
        lessonText.setText(text);
    }

    @Override
    protected void onDestroy() {
        if (textToSpeech != null) {
            textToSpeech.stop();
            textToSpeech.shutdown();
        }
        super.onDestroy();
    }
}