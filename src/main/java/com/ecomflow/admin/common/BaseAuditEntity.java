package com.ecomflow.admin.common;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

/**
 * Lớp trừu tượng BaseAuditEntity cho các thực thể OOP có quản lý dấu vết thời gian.
 * Tự động gán thời gian khởi tạo và cập nhật bằng LocalDateTime thuần.
 */
public abstract class BaseAuditEntity {

    protected static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private String createdAt;
    private String updatedAt;
    private String ingestionTime;

    public BaseAuditEntity() {
        String nowStr = LocalDateTime.now().format(FORMATTER);
        this.createdAt = nowStr;
        this.updatedAt = nowStr;
        this.ingestionTime = nowStr;
    }

    public BaseAuditEntity(String createdAt, String updatedAt, String ingestionTime) {
        String nowStr = LocalDateTime.now().format(FORMATTER);
        this.createdAt = createdAt != null ? createdAt : nowStr;
        this.updatedAt = updatedAt != null ? updatedAt : nowStr;
        this.ingestionTime = ingestionTime != null ? ingestionTime : nowStr;
    }

    public void updateTimestamp() {
        this.updatedAt = LocalDateTime.now().format(FORMATTER);
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public String getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getIngestionTime() {
        return ingestionTime;
    }

    public void setIngestionTime(String ingestionTime) {
        this.ingestionTime = ingestionTime;
    }
}
