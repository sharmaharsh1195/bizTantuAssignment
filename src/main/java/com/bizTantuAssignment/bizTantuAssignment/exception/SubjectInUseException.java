package com.bizTantuAssignment.bizTantuAssignment.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.CONFLICT)
public class SubjectInUseException extends  RuntimeException {
    public SubjectInUseException(String message) {
        super(message);
    }
}