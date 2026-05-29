package com.example.borrowu.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import com.example.borrowu.databinding.ItemActivityBinding;
import com.example.borrowu.models.Activity;

import java.util.concurrent.TimeUnit;

/**
 * 활동 내역 RecyclerView Adapter
 */
public class ActivityAdapter extends ListAdapter<Activity, ActivityAdapter.ViewHolder> {

    public ActivityAdapter() {
        super(new DiffCallback());
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemActivityBinding binding = ItemActivityBinding.inflate(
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

    static class ViewHolder extends RecyclerView.ViewHolder {
        private final ItemActivityBinding binding;

        ViewHolder(ItemActivityBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        void bind(Activity activity) {
            // 물건 이름
            binding.tvActivityTitle.setText(activity.getItem() + " 대여");

            // 시간
            binding.tvActivityTime.setText(getTimeAgo(activity.getTimestamp().getTime()));

            // 상태 (완료)
            binding.tvActivityStatus.setText("완료");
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

    static class DiffCallback extends DiffUtil.ItemCallback<Activity> {
        @Override
        public boolean areItemsTheSame(@NonNull Activity oldItem, @NonNull Activity newItem) {
            return oldItem.getId().equals(newItem.getId());
        }

        @Override
        public boolean areContentsTheSame(@NonNull Activity oldItem, @NonNull Activity newItem) {
            return oldItem.getId().equals(newItem.getId()) &&
                   oldItem.getItem().equals(newItem.getItem());
        }
    }
}
