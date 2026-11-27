package com.queueless.model;

public class QueueJoinResult {

    private boolean success;
    private String message;
    private QueueEntry entry;

    public QueueJoinResult(boolean success, String message) {
        this.success = success;
        this.message = message;
    }

    public QueueJoinResult(boolean success, String message, QueueEntry entry) {
        this.success = success;
        this.message = message;
        this.entry = entry;
    }

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public QueueEntry getEntry() {
        return entry;
    }
}