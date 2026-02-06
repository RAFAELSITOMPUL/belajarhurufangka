package com.example.belajarhurufangka.ui;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.belajarhurufangka.R;
import com.example.belajarhurufangka.adapter.AngkaAdapter;
import com.example.belajarhurufangka.model.AngkaModel;
import com.example.belajarhurufangka.util.SoundHelper;
import java.util.ArrayList;
import java.util.List;

public class AngkaActivity extends AppCompatActivity {
    private SoundHelper soundHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_angka);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayShowTitleEnabled(false);
        }
        toolbar.setNavigationOnClickListener(v -> onBackPressed());

        soundHelper = new SoundHelper(this);
        RecyclerView recyclerView = findViewById(R.id.rvAngka);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 3));

        List<AngkaModel> listAngka = new ArrayList<>();
        for (int i = 0; i <= 20; i++) {
            listAngka.add(new AngkaModel(String.valueOf(i), 0, 0));
        }

        AngkaAdapter adapter = new AngkaAdapter(listAngka, this, soundHelper);
        recyclerView.setAdapter(adapter);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (soundHelper != null) {
            soundHelper.shutdown();
        }
    }
}
