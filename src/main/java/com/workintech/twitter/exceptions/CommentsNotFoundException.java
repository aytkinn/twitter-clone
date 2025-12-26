package com.workintech.twitter.exceptions;

import org.springframework.http.HttpStatus;

public class CommentsNotFoundException extends UserException {

    public CommentsNotFoundException(String message) {
        super(message, HttpStatus.NOT_FOUND);
    }
}
