package com.example.borrowu.data;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.borrowu.models.Activity;
import com.example.borrowu.models.ActivityType;
import com.example.borrowu.models.ChatThread;
import com.example.borrowu.models.RentalRequest;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 앱 데이터 저장소 (Singleton)
 * 실제 앱에서는 Firebase, Room DB 등으로 대체해야 함
 */
public class AppRepository {
    private static AppRepository instance;

    private MutableLiveData<List<RentalRequest>> requests;
    private MutableLiveData<List<ChatThread>> chats;
    private MutableLiveData<List<Activity>> activities;

    // Private constructor (Singleton)
    private AppRepository() {
        requests = new MutableLiveData<>();
        chats = new MutableLiveData<>();
        activities = new MutableLiveData<>();

        // 초기 샘플 데이터
        initSampleData();
    }

    // Singleton instance
    public static synchronized AppRepository getInstance() {
        if (instance == null) {
            instance = new AppRepository();
        }
        return instance;
    }

    private void initSampleData() {
        // 렌탈 요청 초기 데이터
        List<RentalRequest> initialRequests = new ArrayList<>();
        initialRequests.add(new RentalRequest(
                "1",
                "C타입 충전기",
                "1시간",
                "공학관 3층",
                "김철수",
                "컴퓨터공학과",
                new Date(System.currentTimeMillis() - 5 * 60000),
                true
        ));
        initialRequests.add(new RentalRequest(
                "2",
                "우산",
                "2시간",
                "중앙도서관",
                "이영희",
                "컴퓨터공학과",
                new Date(System.currentTimeMillis() - 15 * 60000),
                false
        ));
        initialRequests.add(new RentalRequest(
                "3",
                "노트북 충전기 (삼성)",
                "30분",
                "학생회관 2층",
                "박민수",
                "컴퓨터공학과",
                new Date(System.currentTimeMillis() - 25 * 60000),
                true
        ));
        initialRequests.add(new RentalRequest(
                "4",
                "계산기",
                "1시간",
                "자연과학관 4층",
                "정수진",
                "컴퓨터공학과",
                new Date(System.currentTimeMillis() - 40 * 60000),
                false
        ));
        requests.setValue(initialRequests);

        // 채팅 초기 데이터 (빈 리스트)
        chats.setValue(new ArrayList<>());

        // 활동 초기 데이터
        List<Activity> initialActivities = new ArrayList<>();
        initialActivities.add(new Activity(
                "1",
                "C타입 충전기",
                new Date(System.currentTimeMillis() - 2 * 60 * 60000),
                ActivityType.HELPED
        ));
        initialActivities.add(new Activity(
                "2",
                "우산",
                new Date(System.currentTimeMillis() - 5 * 60 * 60000),
                ActivityType.HELPED
        ));
        initialActivities.add(new Activity(
                "3",
                "계산기",
                new Date(System.currentTimeMillis() - 24 * 60 * 60000),
                ActivityType.RECEIVED
        ));
        activities.setValue(initialActivities);
    }

    // LiveData Getters
    public LiveData<List<RentalRequest>> getRequests() {
        return requests;
    }

    public LiveData<List<ChatThread>> getChats() {
        return chats;
    }

    public LiveData<List<Activity>> getActivities() {
        return activities;
    }

    // 렌탈 요청 추가
    public void addRequest(RentalRequest request) {
        List<RentalRequest> currentList = requests.getValue();

        if (currentList == null) {
            currentList = new ArrayList<>();
        }

        List<RentalRequest> newList = new ArrayList<>(currentList);

        // 새 요청을 맨 위에 추가
        newList.add(0, request);

        requests.setValue(newList);
    }

    // 렌탈 요청 삭제
    public void deleteRequest(String requestId) {
        List<RentalRequest> current = requests.getValue();
        if (current == null) return;

        List<RentalRequest> updated = new ArrayList<>();
        for (RentalRequest request : current) {
            if (!request.getId().equals(requestId)) {
                updated.add(request);
            }
        }
        requests.setValue(updated);
    }

    // 채팅 시작
    public void startChat(String requestId) {
        List<RentalRequest> requestList = requests.getValue();
        if (requestList == null) return;

        RentalRequest request = null;
        for (RentalRequest r : requestList) {
            if (r.getId().equals(requestId)) {
                request = r;
                break;
            }
        }
        if (request == null) return;

        List<ChatThread> chatList = chats.getValue();
        if (chatList == null) chatList = new ArrayList<>();

        // 이미 채팅이 있는지 확인
        for (ChatThread chat : chatList) {
            if (chat.getRequestId().equals(requestId)) {
                return; // 이미 존재
            }
        }

        // 새 채팅 생성
        ChatThread newChat = new ChatThread(
                String.valueOf(System.currentTimeMillis()),
                request.getRequestor(),
                request.getItem() + "에 대한 대화를 시작했습니다",
                new Date(),
                0,
                request.getItem(),
                requestId,
                false
        );

        List<ChatThread> updated = new ArrayList<>(chatList);
        updated.add(0, newChat);
        chats.setValue(updated);
    }

    // 채팅 읽음 처리
    public void markChatAsRead(String chatId) {
        List<ChatThread> chatList = chats.getValue();
        if (chatList == null) return;

        List<ChatThread> updated = new ArrayList<>();
        for (ChatThread chat : chatList) {
            if (chat.getId().equals(chatId)) {
                chat.setUnread(0);
            }
            updated.add(chat);
        }
        chats.setValue(updated);
    }

    // 렌탈 완료 처리
    public void completeRental(String chatId) {
        List<ChatThread> chatList = chats.getValue();
        if (chatList == null) return;

        ChatThread targetChat = null;
        for (ChatThread chat : chatList) {
            if (chat.getId().equals(chatId)) {
                targetChat = chat;
                break;
            }
        }
        if (targetChat == null) return;

        // 채팅 완료 처리
        List<ChatThread> updatedChats = new ArrayList<>();
        for (ChatThread chat : chatList) {
            if (chat.getId().equals(chatId)) {
                chat.setCompleted(true);
            }
            updatedChats.add(chat);
        }
        chats.setValue(updatedChats);

        // 활동 내역 추가
        Activity newActivity = new Activity(
                String.valueOf(System.currentTimeMillis()),
                targetChat.getItem(),
                new Date(),
                ActivityType.HELPED
        );

        List<Activity> activityList = activities.getValue();
        if (activityList == null) activityList = new ArrayList<>();
        List<Activity> updatedActivities = new ArrayList<>(activityList);
        updatedActivities.add(0, newActivity);
        activities.setValue(updatedActivities);
    }

    // 채팅 마지막 메시지 업데이트
    public void updateChatLastMessage(String requestId, String message, boolean increaseUnread) {
        List<ChatThread> chatList = chats.getValue();
        if (chatList == null) return;

        List<ChatThread> updated = new ArrayList<>();
        for (ChatThread chat : chatList) {
            if (chat.getRequestId().equals(requestId)) {
                chat.setLastMessage(message);
                chat.setTimestamp(new Date());
                if (increaseUnread) {
                    chat.setUnread(chat.getUnread() + 1);
                }
            }
            updated.add(chat);
        }
        chats.setValue(updated);
    }

    // 읽지 않은 메시지 총 개수
    public int getTotalUnread() {
        List<ChatThread> chatList = chats.getValue();
        if (chatList == null) return 0;

        int total = 0;
        for (ChatThread chat : chatList) {
            total += chat.getUnread();
        }
        return total;
    }

    // 도움 준 횟수
    public int getHelpedCount() {
        List<Activity> activityList = activities.getValue();
        if (activityList == null) return 0;

        int count = 0;
        for (Activity activity : activityList) {
            if (activity.getType() == ActivityType.HELPED) {
                count++;
            }
        }
        return count;
    }

    // 도움 받은 횟수
    public int getReceivedCount() {
        List<Activity> activityList = activities.getValue();
        if (activityList == null) return 0;

        int count = 0;
        for (Activity activity : activityList) {
            if (activity.getType() == ActivityType.RECEIVED) {
                count++;
            }
        }
        return count;
    }

    // 신뢰도 점수
    public int getTrustScore() {
        int total = getHelpedCount() + getReceivedCount();
        if (total == 0) return 100;
        return Math.min(100, (int)(95 + (getHelpedCount() * 0.5)));
    }
}
