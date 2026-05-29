package com.example.borrowu.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.borrowu.MainActivity;
import com.example.borrowu.adapters.ChatAdapter;
import com.example.borrowu.data.AppRepository;
import com.example.borrowu.databinding.FragmentChatBinding;

/**
 * 채팅 목록 Fragment
 */
public class ChatFragment extends Fragment {

    private FragmentChatBinding binding;
    private ChatAdapter chatAdapter;
    private AppRepository repository;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                            @Nullable Bundle savedInstanceState) {
        binding = FragmentChatBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        repository = AppRepository.getInstance();

        setupRecyclerView();
        observeData();
    }

    private void setupRecyclerView() {
        chatAdapter = new ChatAdapter(chat -> {
            // 채팅 클릭 시 읽음 처리
            repository.markChatAsRead(chat.getId());
            // TODO: 채팅방 화면으로 이동 (ChatRoomActivity)
        });

        binding.rvChatList.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.rvChatList.setAdapter(chatAdapter);
    }

    private void observeData() {
        repository.getChats().observe(getViewLifecycleOwner(), chats -> {
            chatAdapter.submitList(chats);

            // 채팅 배지 업데이트
            int unreadCount = repository.getTotalUnread();
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).updateChatBadge(unreadCount);
            }

            // 빈 상태 표시
            if (chats == null || chats.isEmpty()) {
                binding.rvChatList.setVisibility(View.GONE);
                binding.tvEmptyState.setVisibility(View.VISIBLE);
            } else {
                binding.rvChatList.setVisibility(View.VISIBLE);
                binding.tvEmptyState.setVisibility(View.GONE);
            }
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
