package com.example.belajarhurufangka.ui;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.example.belajarhurufangka.R;

public class RewardActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reward);

        findViewById(R.id.btnBackMenu).setOnClickListener(v -> {
            finish();
        });
    }
}
