package com.rediscache.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class EmployeesException extends RuntimeException {
    public EmployeesException(String message, HttpStatus expectationFailed) {
        super(message);
    }
}
