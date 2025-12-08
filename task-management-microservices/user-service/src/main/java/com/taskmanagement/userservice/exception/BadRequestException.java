package com.taskmanagement.userservice.exception;

public class BadRequestException extends TaskManagementException {

    public BadRequestException(String message) {
        super(message);
    }

    public BadRequestException(String message, Throwable cause) {
        super(message, cause);
    }
}