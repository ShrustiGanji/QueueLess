package com.queueless.model;

import java.sql.Timestamp;

public class QueueEntry {

    private int entryId;
    private int queueId;
    private int userId;
    private int tokenNumber;
    private String status;
    private Timestamp joinedAt;

    public QueueEntry() {
    }

    public QueueEntry(int queueId, int userId, int tokenNumber, String status) {
        this.queueId = queueId;
        this.userId = userId;
        this.tokenNumber = tokenNumber;
        this.status = status;
    }

    public int getEntryId() {
        return entryId;
    }

    public void setEntryId(int entryId) {
        this.entryId = entryId;
    }

    public int getQueueId() {
        return queueId;
    }

    public void setQueueId(int queueId) {
        this.queueId = queueId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getTokenNumber() {
        return tokenNumber;
    }

    public void setTokenNumber(int tokenNumber) {
        this.tokenNumber = tokenNumber;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Timestamp getJoinedAt() {
        return joinedAt;
    }

    public void setJoinedAt(Timestamp joinedAt) {
        this.joinedAt = joinedAt;
    }
}