package com.lifelineai.exception;

import java.time.OffsetDateTime;

public class ApiErrorResponse {

    private boolean success;

    private String message;

    private OffsetDateTime timestamp;

    private String path;

    public ApiErrorResponse() {
    }

    public ApiErrorResponse(boolean success,
                            String message,
                            OffsetDateTime timestamp,
                            String path) {

        this.success = success;
        this.message = message;
        this.timestamp = timestamp;
        this.path = path;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public OffsetDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(OffsetDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }
}