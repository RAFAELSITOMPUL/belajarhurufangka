package com.example.belajarhurufangka;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.example.belajarhurufangka.ui.AngkaActivity;
import com.example.belajarhurufangka.ui.GameCocokkanActivity;
import com.example.belajarhurufangka.ui.HurufActivity;
import com.example.belajarhurufangka.ui.RewardActivity;
import com.example.belajarhurufangka.ui.SettingActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // 1. Ambil setting tema SEBELUM super.onCreate
        SharedPreferences prefs = getSharedPreferences("AppSettings", MODE_PRIVATE);
        String theme = prefs.getString("theme", "Cerah");
        if ("Pastel".equals(theme)) {
            setTheme(R.style.Theme_BelajarHurufAngka_Pastel);
        } else {
            setTheme(R.style.Theme_BelajarHurufAngka);
        }

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        applyGraphicSettings();

        // Navigasi
        findViewById(R.id.btnHuruf).setOnClickListener(v -> startActivity(new Intent(this, HurufActivity.class)));
        findViewById(R.id.btnAngka).setOnClickListener(v -> startActivity(new Intent(this, AngkaActivity.class)));
        findViewById(R.id.btnGame).setOnClickListener(v -> startActivity(new Intent(this, GameCocokkanActivity.class)));

        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);
        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_huruf) startActivity(new Intent(this, HurufActivity.class));
            else if (id == R.id.nav_angka) startActivity(new Intent(this, AngkaActivity.class));
            else if (id == R.id.nav_game) startActivity(new Intent(this, GameCocokkanActivity.class));
            else if (id == R.id.nav_reward) startActivity(new Intent(this, RewardActivity.class));
            else if (id == R.id.nav_setting) startActivity(new Intent(this, SettingActivity.class));
            return true;
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Cek jika tema berubah, restart activity jika perlu
        SharedPreferences prefs = getSharedPreferences("AppSettings", MODE_PRIVATE);
        // Untuk sederhananya kita panggil applyGraphicSettings lagi
        applyGraphicSettings();
    }

    private void applyGraphicSettings() {
        SharedPreferences prefs = getSharedPreferences("AppSettings", MODE_PRIVATE);
        String theme = prefs.getString("theme", "Cerah");
        int resolution = prefs.getInt("resolution", 1);
        
        View mainView = findViewById(android.R.id.content);
        if (mainView == null) return;

        if (resolution == 0) {
            // Low Resolution: Solid Color
            mainView.setBackgroundColor("Pastel".equals(theme) ? Color.parseColor("#E1BEE7") : Color.parseColor("#FFF176"));
        } else {
            // High Resolution: Drawable
            mainView.setBackgroundResource("Pastel".equals(theme) ? R.drawable.bg_pastel : R.drawable.bg_colorful);
        }
    }
}
