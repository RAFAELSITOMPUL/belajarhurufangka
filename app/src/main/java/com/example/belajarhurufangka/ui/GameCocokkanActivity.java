package com.example.belajarhurufangka.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.belajarhurufangka.R;
import com.example.belajarhurufangka.util.RewardManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class GameCocokkanActivity extends AppCompatActivity {
    private TextView tvQuestion, tvScore;
    private Button[] btnOptions = new Button[4];
    private String correctAnswer;
    private RewardManager rewardManager;
    private int score = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game_cocokkan);

        rewardManager = new RewardManager(this);
        tvQuestion = findViewById(R.id.tvQuestion);
        tvScore = findViewById(R.id.tvScore);

        btnOptions[0] = findViewById(R.id.btnOption1);
        btnOptions[1] = findViewById(R.id.btnOption2);
        btnOptions[2] = findViewById(R.id.btnOption3);
        btnOptions[3] = findViewById(R.id.btnOption4);

        for (Button btn : btnOptions) {
            btn.setOnClickListener(v -> checkAnswer(((Button) v).getText().toString()));
        }

        generateQuestion();
    }

    private void generateQuestion() {
        Random random = new Random();
        char correctChar = (char) ('A' + random.nextInt(26));
        correctAnswer = String.valueOf(correctChar);
        tvQuestion.setText("Mana yang huruf " + correctAnswer + "?");

        List<String> options = new ArrayList<>();
        options.add(correctAnswer);
        while (options.size() < 4) {
            String wrong = String.valueOf((char) ('A' + random.nextInt(26)));
            if (!options.contains(wrong)) {
                options.add(wrong);
            }
        }
        Collections.shuffle(options);

        for (int i = 0; i < 4; i++) {
            btnOptions[i].setText(options.get(i));
        }
    }

    private void checkAnswer(String selected) {
        if (selected.equals(correctAnswer)) {
            score++;
            rewardManager.addStar();
            tvScore.setText("Bintang: " + score);
            Toast.makeText(this, "Benar! 🌟", Toast.LENGTH_SHORT).show();
            if (score >= 5) {
                startActivity(new Intent(this, RewardActivity.class));
                finish();
            } else {
                generateQuestion();
            }
        } else {
            Toast.makeText(this, "Coba lagi!", Toast.LENGTH_SHORT).show();
        }
    }
}
