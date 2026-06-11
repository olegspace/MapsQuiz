package com.revin.mapsquiz;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class QuizActivity extends AppCompatActivity {

    private Button btnA, btnB, btnC, btnD;
    private ImageView ivA, ivB, ivC, ivD;
    private int correctAnswer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        TextView tvCity     = findViewById(R.id.tvCity);
        TextView tvQuestion = findViewById(R.id.tvQuestion);
        btnA = findViewById(R.id.btnA);
        btnB = findViewById(R.id.btnB);
        btnC = findViewById(R.id.btnC);
        btnD = findViewById(R.id.btnD);
        ivA  = findViewById(R.id.ivA);
        ivB  = findViewById(R.id.ivB);
        ivC  = findViewById(R.id.ivC);
        ivD  = findViewById(R.id.ivD);

        String city = getIntent().getStringExtra("city");
        String correctComment = "";

        switch (city) {
            case "Москва":
                tvCity.setText("Москва");
                tvQuestion.setText(getString(R.string.q_moscow));
                btnA.setText(getString(R.string.a_moscow_1));
                btnB.setText(getString(R.string.a_moscow_2));
                btnC.setText(getString(R.string.a_moscow_3));
                btnD.setText(getString(R.string.a_moscow_4));
                ivA.setImageResource(R.drawable.moscow_1);
                ivB.setImageResource(R.drawable.moscow_2);
                ivC.setImageResource(R.drawable.moscow_3);
                ivD.setImageResource(R.drawable.moscow_4);
                correctAnswer = 2;
                correctComment = getString(R.string.correct_moscow);
                break;

            case "Париж":
                tvCity.setText("Париж");
                tvQuestion.setText(getString(R.string.q_paris));
                btnA.setText(getString(R.string.a_paris_1));
                btnB.setText(getString(R.string.a_paris_2));
                btnC.setText(getString(R.string.a_paris_3));
                btnD.setText(getString(R.string.a_paris_4));
                ivA.setImageResource(R.drawable.paris_1);
                ivB.setImageResource(R.drawable.paris_2);
                ivC.setImageResource(R.drawable.paris_3);
                ivD.setImageResource(R.drawable.paris_4);
                correctAnswer = 3;
                correctComment = getString(R.string.correct_paris);
                break;

            case "Токио":
                tvCity.setText("Токио");
                tvQuestion.setText(getString(R.string.q_tokyo));
                btnA.setText(getString(R.string.a_tokyo_1));
                btnB.setText(getString(R.string.a_tokyo_2));
                btnC.setText(getString(R.string.a_tokyo_3));
                btnD.setText(getString(R.string.a_tokyo_4));
                ivA.setImageResource(R.drawable.tokyo_1);
                ivB.setImageResource(R.drawable.tokyo_2);
                ivC.setImageResource(R.drawable.tokyo_3);
                ivD.setImageResource(R.drawable.tokyo_4);
                correctAnswer = 4;
                correctComment = getString(R.string.correct_tokyo);
                break;

            case "Нью-Йорк":
                tvCity.setText("Нью-Йорк");
                tvQuestion.setText(getString(R.string.q_newyork));
                btnA.setText(getString(R.string.a_newyork_1));
                btnB.setText(getString(R.string.a_newyork_2));
                btnC.setText(getString(R.string.a_newyork_3));
                btnD.setText(getString(R.string.a_newyork_4));
                ivA.setImageResource(R.drawable.newyork_1);
                ivB.setImageResource(R.drawable.newyork_2);
                ivC.setImageResource(R.drawable.newyork_3);
                ivD.setImageResource(R.drawable.newyork_4);
                correctAnswer = 2;
                correctComment = getString(R.string.correct_newyork);
                break;
        }

        final String finalComment = correctComment;
        final String finalCity = city;

        btnA.setOnClickListener(v -> checkAnswer(1, finalComment, finalCity));
        btnB.setOnClickListener(v -> checkAnswer(2, finalComment, finalCity));
        btnC.setOnClickListener(v -> checkAnswer(3, finalComment, finalCity));
        btnD.setOnClickListener(v -> checkAnswer(4, finalComment, finalCity));
    }

    private void checkAnswer(int chosen, String comment, String city) {
        int wrong   = getColor(R.color.btn_wrong);
        int correct = getColor(R.color.btn_correct);

        btnA.setBackgroundColor(wrong);
        btnB.setBackgroundColor(wrong);
        btnC.setBackgroundColor(wrong);
        btnD.setBackgroundColor(wrong);
        getButtonByNumber(correctAnswer).setBackgroundColor(correct);

        btnA.setEnabled(false);
        btnB.setEnabled(false);
        btnC.setEnabled(false);
        btnD.setEnabled(false);

        boolean isCorrect = (chosen == correctAnswer);

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(isCorrect ?
                        getString(R.string.correct_title) :
                        getString(R.string.wrong_title))
                .setMessage(isCorrect ? comment : "Неверно! Попробуй ещё раз.")
                .setCancelable(false)
                .setPositiveButton(getString(R.string.btn_continue), (dialog, id) -> {
                    dialog.cancel();
                    Intent intent = new Intent(QuizActivity.this, MapsActivity.class);
                    intent.putExtra("answeredCity", city);
                    intent.putExtra("correct", isCorrect);
                    intent.putExtra("Москва",
                            getIntent().getBooleanExtra("Москва", false));
                    intent.putExtra("Париж",
                            getIntent().getBooleanExtra("Париж", false));
                    intent.putExtra("Токио",
                            getIntent().getBooleanExtra("Токио", false));
                    intent.putExtra("Нью-Йорк",
                            getIntent().getBooleanExtra("Нью-Йорк", false));
                    startActivity(intent);
                    finish();
                });
        builder.create().show();
    }

    private Button getButtonByNumber(int n) {
        switch (n) {
            case 1: return btnA;
            case 2: return btnB;
            case 3: return btnC;
            case 4: return btnD;
            default: return btnA;
        }
    }
}