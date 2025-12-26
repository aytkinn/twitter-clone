package com.workintech.twitter.exceptions;

import org.springframework.http.HttpStatus;

public class UsersAlreadyREgisteredExceptions extends UserException {

    public UsersAlreadyREgisteredExceptions(String message) {
        super(message, HttpStatus.CONFLICT);
    }
}
