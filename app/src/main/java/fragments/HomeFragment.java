package com.example.borrowu.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.borrowu.MainActivity;
import com.example.borrowu.R;
import com.example.borrowu.adapters.RentalAdapter;
import com.example.borrowu.data.AppRepository;
import com.example.borrowu.databinding.FragmentHomeBinding;
import com.example.borrowu.dialogs.RequestDialog;
import com.example.borrowu.models.RentalRequest;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class HomeFragment extends Fragment {

    private FragmentHomeBinding binding;
    private RentalAdapter rentalAdapter;
    private AppRepository repository;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentHomeBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view,
                              @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        repository = AppRepository.getInstance();

        setupRecyclerView();
        setupButtons();
        observeData();
    }

    private void setupRecyclerView() {
        rentalAdapter = new RentalAdapter(
                request -> {
                    if (!request.getRequestor().equals("나")) {
                        repository.startChat(request.getId());

                        Toast.makeText(
                                getContext(),
                                request.getRequestor() + "님과 채팅을 시작했습니다",
                                Toast.LENGTH_SHORT
                        ).show();

                        if (getActivity() instanceof MainActivity) {
                            MainActivity activity = (MainActivity) getActivity();
                            activity.getBinding().bottomNavigationView.setSelectedItemId(R.id.nav_chat);
                        }
                    }
                },
                request -> {
                    if (request.getRequestor().equals("나")) {
                        repository.deleteRequest(request.getId());
                        refreshCurrentList();

                        Toast.makeText(
                                getContext(),
                                "요청이 삭제되었습니다",
                                Toast.LENGTH_SHORT
                        ).show();
                    }
                }
        );

        binding.rvRentalFeed.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.rvRentalFeed.setAdapter(rentalAdapter);
    }

    private void setupButtons() {
        binding.btnRegisterRequest.setOnClickListener(v -> showRequestDialog());

        binding.chipGroup.setOnCheckedStateChangeListener((group, checkedIds) -> {
            refreshCurrentList();
        });

        binding.chipAll.setChecked(true);
    }

    private void observeData() {
        repository.getRequests().observe(getViewLifecycleOwner(), requests -> {
            refreshCurrentList();
        });
    }

    private void showRequestDialog() {
        RequestDialog dialog = new RequestDialog((item, duration, location, isUrgent) -> {
            RentalRequest newRequest = new RentalRequest(
                    String.valueOf(System.currentTimeMillis()),
                    item,
                    duration,
                    location,
                    "나",
                    "컴퓨터공학과",
                    new Date(),
                    isUrgent
            );

            repository.addRequest(newRequest);

            // 등록하면 무조건 전체 탭으로 바꾸고 바로 새로고침
            binding.chipAll.setChecked(true);
            filterRequests("전체");

            binding.rvRentalFeed.postDelayed(() -> {
                binding.rvRentalFeed.smoothScrollToPosition(0);
            }, 200);
            Toast.makeText(
                    getContext(),
                    "렌탈 요청이 등록되었습니다",
                    Toast.LENGTH_SHORT
            ).show();
        });

        dialog.show(getParentFragmentManager(), "RequestDialog");
    }

    private void refreshCurrentList() {
        if (binding == null || rentalAdapter == null || repository == null) return;
        filterRequests(getCurrentFilter());
    }

    private String getCurrentFilter() {
        if (binding == null) return "전체";

        int checkedId = binding.chipGroup.getCheckedChipId();

        if (checkedId == R.id.chipAll) return "전체";
        if (checkedId == R.id.chipUrgent) return "긴급";
        if (checkedId == R.id.chipMyBuilding) return "내 건물";
        if (checkedId == R.id.chipElectronics) return "전자기기";

        return "전체";
    }

    private void filterRequests(String filter) {
        if (rentalAdapter == null || repository == null) return;

        List<RentalRequest> allRequests = repository.getRequests().getValue();

        if (allRequests == null) {
            allRequests = new ArrayList<>();
        }

        List<RentalRequest> filtered = new ArrayList<>();

        for (RentalRequest request : allRequests) {
            boolean matches = false;

            if (filter.equals("전체")) {
                matches = true;
            } else if (filter.equals("긴급")) {
                matches = request.isUrgent();
            } else if (filter.equals("내 건물")) {
                matches = request.getLocation() != null && request.getLocation().contains("공학관");
            } else if (filter.equals("전자기기")) {
                String item = request.getItem();
                matches = item != null &&
                        (item.contains("충전기")
                                || item.contains("계산기")
                                || item.contains("노트북"));
            }

            if (matches) {
                filtered.add(request);
            }
        }

        rentalAdapter.submitList(new ArrayList<>(filtered));
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}