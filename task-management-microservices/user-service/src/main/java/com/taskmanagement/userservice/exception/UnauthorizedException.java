package com.taskmanagement.userservice.exception;

public class UnauthorizedException extends TaskManagementException {

    public UnauthorizedException(String message) {
        super(message);
    }
}