package com.example.mathquest;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class QuizActivity extends AppCompatActivity {

    TextView questionText, progressText, resultText;
    Button answer1, answer2, answer3, nextButton;
    ProgressBar progressBar;

    int currentQuestion = 0;
    int score = 0;
    boolean answered = false;
    String language;

    String[] questionsEn = {
            "What is 50% of 100?",
            "What is 1/2 as a percentage?",
            "What is 5 + 7?",
            "What is 3 x 4?",
            "How many sides does a triangle have?"
    };

    String[] questionsSq = {
            "Sa është 50% e 100?",
            "Sa është 1/2 si përqindje?",
            "Sa është 5 + 7?",
            "Sa është 3 x 4?",
            "Sa brinjë ka një trekëndësh?"
    };

    String[][] answersEn = {
            {"25", "50", "75"},
            {"25%", "50%", "100%"},
            {"10", "12", "14"},
            {"7", "12", "15"},
            {"2", "3", "4"}
    };

    String[][] answersSq = {
            {"25", "50", "75"},
            {"25%", "50%", "100%"},
            {"10", "12", "14"},
            {"7", "12", "15"},
            {"2", "3", "4"}
    };

    int[] correctAnswers = {1,1,1,1,1};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        questionText = findViewById(R.id.questionText);
        progressText = findViewById(R.id.progressText);
        resultText = findViewById(R.id.resultText);
        answer1 = findViewById(R.id.answer1);
        answer2 = findViewById(R.id.answer2);
        answer3 = findViewById(R.id.answer3);
        nextButton = findViewById(R.id.nextButton);
        progressBar = findViewById(R.id.progressBar);

        SharedPreferences prefs = getSharedPreferences("MathQuestPrefs", MODE_PRIVATE);
        language = prefs.getString("language", "en");

        loadQuestion();

        answer1.setOnClickListener(v -> checkAnswer(0));
        answer2.setOnClickListener(v -> checkAnswer(1));
        answer3.setOnClickListener(v -> checkAnswer(2));

        nextButton.setOnClickListener(v -> {
            currentQuestion++;

            if (currentQuestion < questionsEn.length) {
                loadQuestion();
            } else {
                finishQuiz();
            }
        });
    }

    private void loadQuestion() {

        answered = false;
        resultText.setText("");
        nextButton.setEnabled(false);

        if(language.equals("sq")){
            questionText.setText(questionsSq[currentQuestion]);
            answer1.setText(answersSq[currentQuestion][0]);
            answer2.setText(answersSq[currentQuestion][1]);
            answer3.setText(answersSq[currentQuestion][2]);

            progressText.setText("Pyetja " + (currentQuestion + 1));
            nextButton.setText("Pyetja tjetër");

        } else {

            questionText.setText(questionsEn[currentQuestion]);
            answer1.setText(answersEn[currentQuestion][0]);
            answer2.setText(answersEn[currentQuestion][1]);
            answer3.setText(answersEn[currentQuestion][2]);

            progressText.setText("Question " + (currentQuestion + 1));
            nextButton.setText("Next Question");
        }

        progressBar.setMax(questionsEn.length);
        progressBar.setProgress(currentQuestion + 1);
    }

    private void checkAnswer(int selectedAnswer){

        if(answered) return;

        answered = true;
        nextButton.setEnabled(true);

        if(selectedAnswer == correctAnswers[currentQuestion]){

            score++;

            if(language.equals("sq")){
                resultText.setText("Saktë!");
            } else {
                resultText.setText("Correct!");
            }

        } else {

            if(language.equals("sq")){
                resultText.setText("Gabim!");
            } else {
                resultText.setText("Wrong!");
            }
        }
    }

    private void finishQuiz(){

        SharedPreferences prefs = getSharedPreferences("MathQuestPrefs", MODE_PRIVATE);

        SharedPreferences.Editor editor = prefs.edit();

        editor.putInt("latestScore", score);

        int best = prefs.getInt("bestScore",0);

        if(score > best){
            editor.putInt("bestScore", score);
        }

        editor.apply();

        if(language.equals("sq")){
            questionText.setText("Kuizi përfundoi!");
            resultText.setText("Pikët: " + score + "/" + questionsEn.length);
        } else {
            questionText.setText("Quiz Finished!");
            resultText.setText("Score: " + score + "/" + questionsEn.length);
        }

        nextButton.setEnabled(false);
    }
}