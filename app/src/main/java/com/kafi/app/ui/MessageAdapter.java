package com.kafi.app.ui;

import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.kafi.app.R;
import com.kafi.app.databinding.ItemMessageBinding;
import com.kafi.app.model.ChatMessage;
import java.util.List;

public class MessageAdapter extends RecyclerView.Adapter<MessageAdapter.MessageViewHolder> {
    public interface OnSpeakListener {
        void onSpeak(String text, String nativeText);
    }

    private final List<ChatMessage> messages;
    private final OnSpeakListener speakListener;

    public MessageAdapter(List<ChatMessage> messages, OnSpeakListener speakListener) {
        this.messages = messages;
        this.speakListener = speakListener;
    }

    @NonNull
    @Override
    public MessageViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemMessageBinding binding = ItemMessageBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new MessageViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull MessageViewHolder holder, int position) {
        ChatMessage message = messages.get(position);
        holder.binding.textMessage.setText(message.getText());
        
        if (message.getNativeText() != null && !message.getNativeText().isEmpty()) {
            holder.binding.textNative.setText(message.getNativeText());
            holder.binding.textNative.setVisibility(View.VISIBLE); // Show by default
        } else {
            holder.binding.textNative.setVisibility(View.GONE);
        }

        // Tap to toggle native translation
        holder.binding.messageContainer.setOnClickListener(v -> {
            if (message.getNativeText() != null && !message.getNativeText().isEmpty()) {
                int vis = holder.binding.textNative.getVisibility();
                holder.binding.textNative.setVisibility(vis == View.VISIBLE ? View.GONE : View.VISIBLE);
            }
        });

        // Speak button click
        if (message.getText() != null && !message.getText().isEmpty()) {
            holder.binding.btnSpeak.setVisibility(View.VISIBLE);
            holder.binding.btnSpeak.setOnClickListener(v -> {
                if (speakListener != null) {
                    speakListener.onSpeak(message.getText(), message.getNativeText());
                }
            });
        } else {
            holder.binding.btnSpeak.setVisibility(View.GONE);
        }

        if (!message.isUser() && message.getVideoUrl() != null && !message.getVideoUrl().isEmpty()) {
            String title = message.getVideoTitle() != null ? message.getVideoTitle() : "Watch Video";
            holder.binding.btnVideoLink.setText(title);
            holder.binding.btnVideoLink.setVisibility(View.VISIBLE);
            holder.binding.btnVideoLink.setOnClickListener(v -> {
                android.content.Intent intent = new android.content.Intent(android.content.Intent.ACTION_VIEW, android.net.Uri.parse(message.getVideoUrl()));
                v.getContext().startActivity(intent);
            });
        } else {
            holder.binding.btnVideoLink.setVisibility(View.GONE);
        }

        LinearLayout.LayoutParams params = (LinearLayout.LayoutParams) holder.binding.messageContainer.getLayoutParams();
        if (message.isUser()) {
            params.gravity = Gravity.END;
            holder.binding.messageContainer.setBackgroundResource(R.drawable.bg_message_user);
            holder.binding.textCorrection.setVisibility(View.GONE);
        } else {
            params.gravity = Gravity.START;
            holder.binding.messageContainer.setBackgroundResource(R.drawable.bg_message_ai);
            
            if (message.getCorrection() != null && !message.getCorrection().isEmpty()) {
                holder.binding.textCorrection.setText("Correction: " + message.getCorrection());
                holder.binding.textCorrection.setVisibility(View.VISIBLE);
            } else {
                holder.binding.textCorrection.setVisibility(View.GONE);
            }
        }
        holder.binding.messageContainer.setLayoutParams(params);
    }

    @Override
    public int getItemCount() {
        return messages.size();
    }

    static class MessageViewHolder extends RecyclerView.ViewHolder {
        ItemMessageBinding binding;
        MessageViewHolder(ItemMessageBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
