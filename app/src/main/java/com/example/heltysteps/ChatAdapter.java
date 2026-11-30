package com.example.heltysteps;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ChatAdapter extends RecyclerView.Adapter<ChatAdapter.ChatViewHolder> {

    private final Context context;
    private final List<ChatMessage> chatList;

    public ChatAdapter(Context context, List<ChatMessage> chatList) {
        this.context = context;
        this.chatList = chatList;
    }

    @NonNull
    @Override
    public ChatViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_chat_message, parent, false);
        return new ChatViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ChatViewHolder holder, int position) {
        ChatMessage message = chatList.get(position);

        if (message.isUser()) {
            holder.userBubbleContainer.setVisibility(View.VISIBLE);
            holder.aiBubbleContainer.setVisibility(View.GONE);
            holder.tvUserText.setText(message.getMessage());
        } else {
            holder.userBubbleContainer.setVisibility(View.GONE);
            holder.aiBubbleContainer.setVisibility(View.VISIBLE);
            holder.tvAiText.setText(message.getMessage());
        }
    }

    @Override
    public int getItemCount() {
        return chatList.size();
    }

    public static class ChatViewHolder extends RecyclerView.ViewHolder {
        LinearLayout userBubbleContainer;
        LinearLayout aiBubbleContainer;
        TextView tvUserText;
        TextView tvAiText;

        public ChatViewHolder(@NonNull View itemView) {
            super(itemView);
            userBubbleContainer = itemView.findViewById(R.id.userBubbleContainer);
            aiBubbleContainer = itemView.findViewById(R.id.aiBubbleContainer);
            tvUserText = itemView.findViewById(R.id.tvUserText);
            tvAiText = itemView.findViewById(R.id.tvAiText);
        }
    }
}
