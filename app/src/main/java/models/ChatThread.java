package com.example.borrowu.models;

import java.util.Date;

/**
 * 채팅 스레드 데이터 모델
 */
public class ChatThread {
    private String id;
    private String user;              // 채팅 상대방 이름
    private String lastMessage;       // 마지막 메시지
    private Date timestamp;           // 마지막 메시지 시간
    private int unread;               // 읽지 않은 메시지 개수
    private String item;              // 렌탈 물건 이름
    private String requestId;         // 관련 렌탈 요청 ID
    private boolean completed;        // 렌탈 완료 여부

    public ChatThread(String id, String user, String lastMessage, Date timestamp,
                     int unread, String item, String requestId, boolean completed) {
        this.id = id;
        this.user = user;
        this.lastMessage = lastMessage;
        this.timestamp = timestamp;
        this.unread = unread;
        this.item = item;
        this.requestId = requestId;
        this.completed = completed;
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getUser() {
        return user;
    }

    public String getLastMessage() {
        return lastMessage;
    }

    public Date getTimestamp() {
        return timestamp;
    }

    public int getUnread() {
        return unread;
    }

    public String getItem() {
        return item;
    }

    public String getRequestId() {
        return requestId;
    }

    public boolean isCompleted() {
        return completed;
    }

    // Setters
    public void setId(String id) {
        this.id = id;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public void setLastMessage(String lastMessage) {
        this.lastMessage = lastMessage;
    }

    public void setTimestamp(Date timestamp) {
        this.timestamp = timestamp;
    }

    public void setUnread(int unread) {
        this.unread = unread;
    }

    public void setItem(String item) {
        this.item = item;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }
}
