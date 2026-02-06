package com.example.belajarhurufangka.ui;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.belajarhurufangka.R;
import com.example.belajarhurufangka.adapter.HurufAdapter;
import com.example.belajarhurufangka.model.HurufModel;
import com.example.belajarhurufangka.util.SoundHelper;
import java.util.ArrayList;
import java.util.List;

public class HurufActivity extends AppCompatActivity {
    private SoundHelper soundHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_huruf);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayShowTitleEnabled(false);
        }
        toolbar.setNavigationOnClickListener(v -> onBackPressed());

        soundHelper = new SoundHelper(this);
        RecyclerView recyclerView = findViewById(R.id.rvHuruf);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 3));

        List<HurufModel> listHuruf = new ArrayList<>();
        for (char c = 'A'; c <= 'Z'; c++) {
            listHuruf.add(new HurufModel(String.valueOf(c), 0, 0));
        }

        HurufAdapter adapter = new HurufAdapter(listHuruf, this, soundHelper);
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
