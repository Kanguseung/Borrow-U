package com.example.borrowu.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import com.example.borrowu.databinding.ItemChatBinding;
import com.example.borrowu.models.ChatThread;

import java.util.concurrent.TimeUnit;

/**
 * 채팅 목록 RecyclerView Adapter
 */
public class ChatAdapter extends ListAdapter<ChatThread, ChatAdapter.ViewHolder> {

    public interface OnChatClickListener {
        void onChatClick(ChatThread chat);
    }

    private final OnChatClickListener onChatClick;

    public ChatAdapter(OnChatClickListener onChatClick) {
        super(new DiffCallback());
        this.onChatClick = onChatClick;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemChatBinding binding = ItemChatBinding.inflate(
                LayoutInflater.from(parent.getContext()),
                parent,
                false
        );
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.bind(getItem(position));
    }

    class ViewHolder extends RecyclerView.ViewHolder {
        private final ItemChatBinding binding;

        ViewHolder(ItemChatBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        void bind(ChatThread chat) {
            // 사용자 이름
            binding.tvChatPartner.setText(chat.getUser());

            // 물건명
            binding.tvItemName.setText(chat.getItem() + " 렌탈");

            // 마지막 메시지
            binding.tvLastMessage.setText(chat.getLastMessage());

            // 시간
            binding.tvLastTime.setText(getTimeAgo(chat.getTimestamp().getTime()));

            // 읽지 않은 메시지 뱃지
            if (chat.getUnread() > 0) {
                binding.tvUnreadBadge.setVisibility(View.VISIBLE);
                binding.tvUnreadBadge.setText(String.valueOf(chat.getUnread()));
            } else {
                binding.tvUnreadBadge.setVisibility(View.GONE);
            }

            // 완료 뱃지
            if (chat.isCompleted()) {
                binding.tvCompletedBadge.setVisibility(View.VISIBLE);
            } else {
                binding.tvCompletedBadge.setVisibility(View.GONE);
            }

            // 클릭 이벤트
            binding.getRoot().setOnClickListener(v -> onChatClick.onChatClick(chat));
        }

        private String getTimeAgo(long timestamp) {
            long now = System.currentTimeMillis();
            long diff = now - timestamp;
            long minutes = TimeUnit.MILLISECONDS.toMinutes(diff);

            if (minutes < 1) return "방금 전";
            if (minutes < 60) return minutes + "분 전";

            long hours = TimeUnit.MILLISECONDS.toHours(diff);
            if (hours < 24) return hours + "시간 전";

            long days = TimeUnit.MILLISECONDS.toDays(diff);
            return days + "일 전";
        }
    }

    static class DiffCallback extends DiffUtil.ItemCallback<ChatThread> {
        @Override
        public boolean areItemsTheSame(@NonNull ChatThread oldItem, @NonNull ChatThread newItem) {
            return oldItem.getId().equals(newItem.getId());
        }

        @Override
        public boolean areContentsTheSame(@NonNull ChatThread oldItem, @NonNull ChatThread newItem) {
            return oldItem.getId().equals(newItem.getId()) &&
                   oldItem.getLastMessage().equals(newItem.getLastMessage()) &&
                   oldItem.getUnread() == newItem.getUnread() &&
                   oldItem.isCompleted() == newItem.isCompleted();
        }
    }
}
