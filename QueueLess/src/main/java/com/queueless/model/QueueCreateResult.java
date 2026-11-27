package com.queueless.model;

public class QueueCreateResult {

    private boolean success;
    private String message;

    public QueueCreateResult(boolean success, String message) {
        this.success = success;
        this.message = message;
    }

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }
}