package com.example.belajarhurufangka.adapter;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.belajarhurufangka.R;
import com.example.belajarhurufangka.model.HurufModel;
import com.example.belajarhurufangka.util.SoundHelper;
import java.util.List;

public class HurufAdapter extends RecyclerView.Adapter<HurufAdapter.ViewHolder> {
    private List<HurufModel> listHuruf;
    private SoundHelper soundHelper;
    private int resolution;

    public HurufAdapter(List<HurufModel> listHuruf, Context context, SoundHelper soundHelper) {
        this.listHuruf = listHuruf;
        this.soundHelper = soundHelper;
        
        SharedPreferences prefs = context.getSharedPreferences("AppSettings", Context.MODE_PRIVATE);
        this.resolution = prefs.getInt("resolution", 1);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_huruf, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        HurufModel model = listHuruf.get(position);
        holder.tvHuruf.setText(model.getHuruf());
        
        // Implementasi Resolusi: Jika rendah, matikan elevasi/shadow agar lebih enteng
        if (resolution == 0) {
            holder.itemView.setElevation(0f);
        }

        holder.itemView.setOnClickListener(v -> {
            soundHelper.speak(model.getHuruf());
        });
    }

    @Override
    public int getItemCount() {
        return listHuruf.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvHuruf;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvHuruf = itemView.findViewById(R.id.tvHurufItem);
        }
    }
}
