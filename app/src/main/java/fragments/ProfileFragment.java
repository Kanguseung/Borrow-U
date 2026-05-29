package com.example.borrowu.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.borrowu.adapters.ActivityAdapter;
import com.example.borrowu.data.AppRepository;
import com.example.borrowu.databinding.FragmentProfileBinding;
import com.example.borrowu.models.Activity;

import java.util.ArrayList;
import java.util.List;

/**
 * 프로필 Fragment
 * 사용자 통계 및 활동 내역 표시
 */
public class ProfileFragment extends Fragment {

    private FragmentProfileBinding binding;
    private ActivityAdapter activityAdapter;
    private AppRepository repository;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                            @Nullable Bundle savedInstanceState) {
        binding = FragmentProfileBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        repository = AppRepository.getInstance();

        setupRecyclerView();
        observeData();
        setupButtons();
    }

    private void setupRecyclerView() {
        activityAdapter = new ActivityAdapter();

        binding.rvRecentActivity.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.rvRecentActivity.setAdapter(activityAdapter);
        binding.rvRecentActivity.setNestedScrollingEnabled(false);
    }

    private void observeData() {
        // 통계 업데이트
        repository.getActivities().observe(getViewLifecycleOwner(), activities -> {
            binding.tvHelpGivenCount.setText(String.valueOf(repository.getHelpedCount()));
            binding.tvHelpReceivedCount.setText(String.valueOf(repository.getReceivedCount()));
            binding.tvTrustRate.setText(repository.getTrustScore() + "%");

            // 최근 활동 (최대 5개)
            List<Activity> recentActivities = new ArrayList<>();
            int count = Math.min(activities.size(), 5);
            for (int i = 0; i < count; i++) {
                recentActivities.add(activities.get(i));
            }
            activityAdapter.submitList(recentActivities);

            // 빈 상태 표시
            if (activities.isEmpty()) {
                binding.rvRecentActivity.setVisibility(View.GONE);
                binding.tvEmptyActivity.setVisibility(View.VISIBLE);
            } else {
                binding.rvRecentActivity.setVisibility(View.VISIBLE);
                binding.tvEmptyActivity.setVisibility(View.GONE);
            }
        });
    }

    private void setupButtons() {
        // 학생증 인증 버튼
        binding.btnVerifyStudent.setOnClickListener(v -> {
            // TODO: 학생증 인증 다이얼로그 또는 액티비티 실행
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
