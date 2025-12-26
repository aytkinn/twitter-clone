package com.workintech.twitter.exceptions;

import org.springframework.http.HttpStatus;

public class TweetsNotFoundException extends UserException {

    public TweetsNotFoundException(String message) {
        super(message, HttpStatus.NOT_FOUND);
    }
}
