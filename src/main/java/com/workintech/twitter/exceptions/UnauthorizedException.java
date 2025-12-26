package com.workintech.twitter.exceptions;

import org.springframework.http.HttpStatus;

public class UnauthorizedException extends UserException {
    public UnauthorizedException(String message) {
        super(message, HttpStatus.FORBIDDEN);
    }
}

