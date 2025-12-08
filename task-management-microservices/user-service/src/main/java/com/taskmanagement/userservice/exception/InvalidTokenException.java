package com.taskmanagement.userservice.exception;

public class InvalidTokenException extends TaskManagementException {

    public InvalidTokenException(String message) {
        super(message);
    }

    public InvalidTokenException(String message, Throwable cause) {
        super(message, cause);
    }
}