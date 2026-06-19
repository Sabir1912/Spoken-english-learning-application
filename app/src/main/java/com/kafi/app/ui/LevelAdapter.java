package com.kafi.app.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.kafi.app.databinding.ItemLevelBinding;
import com.kafi.app.model.Level;
import java.util.List;

public class LevelAdapter extends RecyclerView.Adapter<LevelAdapter.LevelViewHolder> {
    private final List<Level> levels;
    private final OnLevelClickListener listener;

    public interface OnLevelClickListener {
        void onLevelClick(Level level);
    }

    public LevelAdapter(List<Level> levels, OnLevelClickListener listener) {
        this.levels = levels;
        this.listener = listener;
    }

    @NonNull
    @Override
    public LevelViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemLevelBinding binding = ItemLevelBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new LevelViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull LevelViewHolder holder, int position) {
        Level level = levels.get(position);
        holder.binding.textLevelTitle.setText(level.getTitle());
        holder.binding.textLevelDesc.setText(level.getDescription());
        holder.binding.levelIcon.setImageResource(level.getIconRes());
        
        if (level.isLocked()) {
            holder.binding.btnLevelAction.setAlpha(0.3f);
            holder.binding.getRoot().setAlpha(0.6f);
        } else {
            holder.binding.btnLevelAction.setAlpha(1.0f);
            holder.binding.getRoot().setAlpha(1.0f);
        }

        holder.itemView.setOnClickListener(v -> {
            if (!level.isLocked()) {
                listener.onLevelClick(level);
            }
        });
    }

    @Override
    public int getItemCount() {
        return levels.size();
    }

    static class LevelViewHolder extends RecyclerView.ViewHolder {
        ItemLevelBinding binding;
        LevelViewHolder(ItemLevelBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
