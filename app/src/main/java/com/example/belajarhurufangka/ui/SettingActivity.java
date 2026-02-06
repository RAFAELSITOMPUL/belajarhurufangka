package com.example.belajarhurufangka.ui;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.example.belajarhurufangka.R;
import com.google.android.material.switchmaterial.SwitchMaterial;

public class SettingActivity extends AppCompatActivity {

    private RadioGroup themeGroup;
    private SwitchMaterial switchAnimation, switchSound;
    private Spinner spinnerResolution, spinnerSpeed;
    private Button btnSave;
    private SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // Ambil preferensi tema sebelum super.onCreate
        prefs = getSharedPreferences("AppSettings", MODE_PRIVATE);
        String theme = prefs.getString("theme", "Cerah");
        if ("Pastel".equals(theme)) {
            setTheme(R.style.Theme_BelajarHurufAngka_Pastel);
        } else {
            setTheme(R.style.Theme_BelajarHurufAngka);
        }

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_setting);

        Toolbar toolbar = findViewById(R.id.toolbarSetting);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> onBackPressed());

        themeGroup = findViewById(R.id.themeGroup);
        switchAnimation = findViewById(R.id.switchAnimation);
        switchSound = findViewById(R.id.switchSound);
        spinnerResolution = findViewById(R.id.spinnerResolution);
        spinnerSpeed = findViewById(R.id.spinnerSpeed);
        btnSave = findViewById(R.id.btnSave);

        loadSettings();

        // Pastikan klik tombol Simpan berfungsi
        btnSave.setOnClickListener(v -> saveSettings());
    }

    private void loadSettings() {
        String theme = prefs.getString("theme", "Cerah");
        if (theme.equals("Cerah")) themeGroup.check(R.id.themeBright);
        else themeGroup.check(R.id.themePastel);

        switchAnimation.setChecked(prefs.getBoolean("animation", true));
        switchSound.setChecked(prefs.getBoolean("sound", true));
        spinnerResolution.setSelection(prefs.getInt("resolution", 1));
        spinnerSpeed.setSelection(prefs.getInt("speed", 1));
    }

    private void saveSettings() {
        SharedPreferences.Editor editor = prefs.edit();

        // Tentukan tema yang dipilih
        String selectedTheme = (themeGroup.getCheckedRadioButtonId() == R.id.themeBright) ? "Cerah" : "Pastel";
        
        editor.putString("theme", selectedTheme);
        editor.putBoolean("animation", switchAnimation.isChecked());
        editor.putBoolean("sound", switchSound.isChecked());
        editor.putInt("resolution", spinnerResolution.getSelectedItemPosition());
        editor.putInt("speed", spinnerSpeed.getSelectedItemPosition());

        editor.apply();
        
        // Berikan feedback ke user
        Toast.makeText(this, "Pengaturan disimpan!", Toast.LENGTH_SHORT).show();
        
        // Kembali ke MainActivity agar perubahan tema terlihat
        finish();
    }
}
