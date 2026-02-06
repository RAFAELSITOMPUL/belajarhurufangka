package com.example.belajarhurufangka.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.belajarhurufangka.R;
import com.example.belajarhurufangka.model.AngkaModel;
import com.example.belajarhurufangka.util.SoundHelper;
import java.util.List;

public class AngkaAdapter extends RecyclerView.Adapter<AngkaAdapter.ViewHolder> {
    private List<AngkaModel> listAngka;
    private SoundHelper soundHelper;

    public AngkaAdapter(List<AngkaModel> listAngka, Context context, SoundHelper soundHelper) {
        this.listAngka = listAngka;
        this.soundHelper = soundHelper;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_angka, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        AngkaModel model = listAngka.get(position);
        holder.tvAngka.setText(model.getAngka());
        holder.itemView.setOnClickListener(v -> {
            soundHelper.speak(model.getAngka());
        });
    }

    @Override
    public int getItemCount() {
        return listAngka.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvAngka;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvAngka = itemView.findViewById(R.id.tvAngkaItem);
        }
    }
}
