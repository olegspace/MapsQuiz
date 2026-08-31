package com.revin.mapsquiz;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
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
        tvCity.setText(city);

        // Загружаем данные из БД
        DBHelper dbHelper = new DBHelper(this);
        SQLiteDatabase database = dbHelper.getWritableDatabase();

        // Получаем вопрос для города
        Cursor questionCursor = database.rawQuery(
                "SELECT _id, question, correct_answer, correct_comment FROM questions WHERE city = ?",
                new String[]{city});
        questionCursor.moveToFirst();

        int questionId = questionCursor.getInt(0);
        String questionText = questionCursor.getString(1);
        correctAnswer = questionCursor.getInt(2);
        String correctComment = questionCursor.getString(3);
        questionCursor.close();

        tvQuestion.setText(questionText);

        // Получаем ответы для этого вопроса
        Cursor answerCursor = database.rawQuery(
                "SELECT answer_text FROM answers WHERE question_id = ?",
                new String[]{String.valueOf(questionId)});

        answerCursor.moveToFirst();
        btnA.setText(answerCursor.getString(0)); answerCursor.moveToNext();
        btnB.setText(answerCursor.getString(0)); answerCursor.moveToNext();
        btnC.setText(answerCursor.getString(0)); answerCursor.moveToNext();
        btnD.setText(answerCursor.getString(0));
        answerCursor.close();

        // Изображения остаются как прежде
        switch (city) {
            case "Москва":
                ivA.setImageResource(R.drawable.moscow_1);
                ivB.setImageResource(R.drawable.moscow_2);
                ivC.setImageResource(R.drawable.moscow_3);
                ivD.setImageResource(R.drawable.moscow_4);
                break;
            case "Париж":
                ivA.setImageResource(R.drawable.paris_1);
                ivB.setImageResource(R.drawable.paris_2);
                ivC.setImageResource(R.drawable.paris_3);
                ivD.setImageResource(R.drawable.paris_4);
                break;
            case "Токио":
                ivA.setImageResource(R.drawable.tokyo_1);
                ivB.setImageResource(R.drawable.tokyo_2);
                ivC.setImageResource(R.drawable.tokyo_3);
                ivD.setImageResource(R.drawable.tokyo_4);
                break;
            case "Нью-Йорк":
                ivA.setImageResource(R.drawable.newyork_1);
                ivB.setImageResource(R.drawable.newyork_2);
                ivC.setImageResource(R.drawable.newyork_3);
                ivD.setImageResource(R.drawable.newyork_4);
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