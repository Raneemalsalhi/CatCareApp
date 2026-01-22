package com.example.catcare;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
public class MessageAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private List<Message> messageList;
    private static final int USER = 0;
    private static final int BOT = 1;
    public MessageAdapter(List<Message> messageList) {
        this.messageList = messageList;
    }
    @Override
    public int getItemViewType(int position) {
        return messageList.get(position).isUser() ? USER : BOT;
    }
    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == USER) {
            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.user_message, parent, false);
            return new UserViewHolder(view);
        } else {
            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.bot_message, parent, false);
            return new BotViewHolder(view);
        }
    }
    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        Message message = messageList.get(position);
        if (holder.getItemViewType() == USER) {
            ((UserViewHolder) holder).tvMessageUser.setText(message.getText());
        } else {
            ((BotViewHolder) holder).tvMessageBot.setText(message.getText());
        }
    }
    @Override
    public int getItemCount() {
        return messageList.size();
    }
    static class UserViewHolder extends RecyclerView.ViewHolder {
        TextView tvMessageUser;
        UserViewHolder(@NonNull View itemView) {
            super(itemView);
            tvMessageUser = itemView.findViewById(R.id.textVUser);
        }
    }
    static class BotViewHolder extends RecyclerView.ViewHolder {
        TextView tvMessageBot;
        BotViewHolder(@NonNull View itemView) {
            super(itemView);
            tvMessageBot = itemView.findViewById(R.id.textVBot);
        }
    }
}
