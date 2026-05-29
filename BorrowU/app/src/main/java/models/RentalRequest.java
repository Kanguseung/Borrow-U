package com.example.borrowu.models;

import java.util.Date;

/**
 * 렌탈 요청 데이터 모델
 */
public class RentalRequest {
    private String id;
    private String item;              // 물건 이름
    private String duration;          // 필요한 시간 (예: "1시간", "30분")
    private String location;          // 현재 위치
    private String requestor;         // 요청자 이름
    private String department;        // 학과
    private Date timestamp;           // 등록 시간
    private boolean urgent;           // 긴급 여부

    public RentalRequest(String id, String item, String duration, String location,
                        String requestor, String department, Date timestamp, boolean urgent) {
        this.id = id;
        this.item = item;
        this.duration = duration;
        this.location = location;
        this.requestor = requestor;
        this.department = department;
        this.timestamp = timestamp;
        this.urgent = urgent;
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getItem() {
        return item;
    }

    public String getDuration() {
        return duration;
    }

    public String getLocation() {
        return location;
    }

    public String getRequestor() {
        return requestor;
    }

    public String getDepartment() {
        return department;
    }

    public Date getTimestamp() {
        return timestamp;
    }

    public boolean isUrgent() {
        return urgent;
    }

    // Setters
    public void setId(String id) {
        this.id = id;
    }

    public void setItem(String item) {
        this.item = item;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setRequestor(String requestor) {
        this.requestor = requestor;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setTimestamp(Date timestamp) {
        this.timestamp = timestamp;
    }

    public void setUrgent(boolean urgent) {
        this.urgent = urgent;
    }
}
