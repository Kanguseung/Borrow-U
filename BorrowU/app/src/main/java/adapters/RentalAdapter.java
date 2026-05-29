package com.example.borrowu.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import com.example.borrowu.databinding.ItemRentalCardBinding;
import com.example.borrowu.models.RentalRequest;

import java.util.concurrent.TimeUnit;

/**
 * 렌탈 요청 RecyclerView Adapter
 */
public class RentalAdapter extends ListAdapter<RentalRequest, RentalAdapter.ViewHolder> {

    public interface OnHelpClickListener {
        void onHelpClick(RentalRequest request);
    }

    public interface OnDeleteClickListener {
        void onDeleteClick(RentalRequest request);
    }

    private final OnHelpClickListener onHelpClick;
    private final OnDeleteClickListener onDeleteClick;

    public RentalAdapter(OnHelpClickListener onHelpClick, OnDeleteClickListener onDeleteClick) {
        super(new DiffCallback());
        this.onHelpClick = onHelpClick;
        this.onDeleteClick = onDeleteClick;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemRentalCardBinding binding = ItemRentalCardBinding.inflate(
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
        private final ItemRentalCardBinding binding;

        ViewHolder(ItemRentalCardBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        void bind(RentalRequest request) {
            // 물건 이름
            binding.tvItemName.setText(request.getItem());

            // 긴급 뱃지
            binding.tvUrgentBadge.setVisibility(request.isUrgent() ? View.VISIBLE : View.GONE);

            // 시간 경과
            binding.tvPostedTime.setText(getTimeAgo(request.getTimestamp().getTime()));

            // 요청자 정보
            binding.tvRequester.setText(request.getRequestor() + " · " + request.getDepartment());

            // 시간 제한
            binding.tvTimeLimit.setText(request.getDuration());

            // 위치
            binding.tvLocation.setText(request.getLocation());

            // 내가 등록한 요청인 경우
            if (request.getRequestor().equals("나")) {
                binding.btnHelp.setVisibility(View.GONE);
                binding.btnChat.setVisibility(View.GONE);
                binding.btnDelete.setVisibility(View.VISIBLE);

                binding.btnDelete.setOnClickListener(v -> onDeleteClick.onDeleteClick(request));
            } else {
                binding.btnHelp.setVisibility(View.VISIBLE);
                binding.btnChat.setVisibility(View.GONE); // 도와주기로 통합
                binding.btnDelete.setVisibility(View.GONE);

                binding.btnHelp.setOnClickListener(v -> onHelpClick.onHelpClick(request));
            }
        }

        private String getTimeAgo(long timestamp) {
            long now = System.currentTimeMillis();
            long diff = now - timestamp;
            long minutes = TimeUnit.MILLISECONDS.toMinutes(diff);

            if (minutes < 1) return "방금 전";
            if (minutes < 60) return minutes + "분 전";

            long hours = TimeUnit.MILLISECONDS.toHours(diff);
            return hours + "시간 전";
        }
    }

    static class DiffCallback extends DiffUtil.ItemCallback<RentalRequest> {
        @Override
        public boolean areItemsTheSame(@NonNull RentalRequest oldItem, @NonNull RentalRequest newItem) {
            return oldItem.getId().equals(newItem.getId());
        }

        @Override
        public boolean areContentsTheSame(@NonNull RentalRequest oldItem, @NonNull RentalRequest newItem) {
            return oldItem.getId().equals(newItem.getId()) &&
                   oldItem.getItem().equals(newItem.getItem()) &&
                   oldItem.isUrgent() == newItem.isUrgent();
        }
    }
}
