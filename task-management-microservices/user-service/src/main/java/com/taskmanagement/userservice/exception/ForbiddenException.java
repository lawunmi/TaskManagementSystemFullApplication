package com.taskmanagement.userservice.exception;

public class ForbiddenException extends TaskManagementException {

    public ForbiddenException(String message) {
        super(message);
    }
}