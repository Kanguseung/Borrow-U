package com.example.borrowu;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.example.borrowu.databinding.ActivityMainBinding;
import com.example.borrowu.fragments.ChatFragment;
import com.example.borrowu.fragments.HomeFragment;
import com.example.borrowu.fragments.ProfileFragment;
import com.google.android.material.badge.BadgeDrawable;

/**
 * 메인 액티비티
 * 하단 네비게이션으로 3개의 Fragment 전환
 */
public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private BadgeDrawable chatBadge;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // 초기 Fragment 설정
        if (savedInstanceState == null) {
            replaceFragment(new HomeFragment());
        }

        // 하단 네비게이션 설정
        setupBottomNavigation();

        // 채팅 배지 설정
        setupChatBadge();
    }

    private void setupBottomNavigation() {
        binding.bottomNavigationView.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();

            if (itemId == R.id.nav_home) {
                replaceFragment(new HomeFragment());
                return true;
            } else if (itemId == R.id.nav_chat) {
                replaceFragment(new ChatFragment());
                // 채팅 탭 진입 시 배지 숨김
                if (chatBadge != null) {
                    chatBadge.setVisible(false);
                }
                return true;
            } else if (itemId == R.id.nav_profile) {
                replaceFragment(new ProfileFragment());
                return true;
            }

            return false;
        });
    }

    private void setupChatBadge() {
        chatBadge = binding.bottomNavigationView.getOrCreateBadge(R.id.nav_chat);
        chatBadge.setBackgroundColor(getColor(R.color.red_500));
        chatBadge.setBadgeTextColor(getColor(R.color.white));
    }

    private void replaceFragment(Fragment fragment) {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
    }

    /**
     * 채팅 배지 업데이트 (Fragment에서 호출)
     */
    public void updateChatBadge(int count) {
        if (chatBadge != null) {
            chatBadge.setVisible(count > 0);
            chatBadge.setNumber(count);
        }
    }

    public ActivityMainBinding getBinding() {
        return binding;
    }
}
