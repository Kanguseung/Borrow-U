package com.example.borrowu.models;

import java.util.Date;

/**
 * 사용자 활동 내역 데이터 모델
 */
public class Activity {
    private String id;
    private String item;              // 물건 이름
    private Date timestamp;           // 활동 시간
    private ActivityType type;        // 활동 유형 (도와줌/도움받음)

    public Activity(String id, String item, Date timestamp, ActivityType type) {
        this.id = id;
        this.item = item;
        this.timestamp = timestamp;
        this.type = type;
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getItem() {
        return item;
    }

    public Date getTimestamp() {
        return timestamp;
    }

    public ActivityType getType() {
        return type;
    }

    // Setters
    public void setId(String id) {
        this.id = id;
    }

    public void setItem(String item) {
        this.item = item;
    }

    public void setTimestamp(Date timestamp) {
        this.timestamp = timestamp;
    }

    public void setType(ActivityType type) {
        this.type = type;
    }
}
