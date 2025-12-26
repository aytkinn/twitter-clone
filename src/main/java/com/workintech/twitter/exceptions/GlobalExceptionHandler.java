package com.workintech.twitter.exceptions;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.time.LocalDateTime;

@ControllerAdvice
@Slf4j
public class GlobalExceptionHandler {
    @ExceptionHandler(UserException.class)
    public ResponseEntity<UserErrorResponse> handleException(UserException userException){

        UserErrorResponse userErrorResponse = new UserErrorResponse();
        userErrorResponse.setMessage(userException.getMessage());
        userErrorResponse.setStatus(userException.getHttpStatus().value());
        userErrorResponse.setTimestamp(System.currentTimeMillis());
        userErrorResponse.setLocalDateTime(LocalDateTime.now());

        return new ResponseEntity<>(userErrorResponse,userException.getHttpStatus());

    }
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<UserErrorResponse> handleExceptions(MethodArgumentTypeMismatchException exception) {

        UserErrorResponse userErrorResponse = new UserErrorResponse();
        userErrorResponse.setMessage(exception.getMessage());
        userErrorResponse.setStatus(HttpStatus.BAD_REQUEST.value());
        userErrorResponse.setTimestamp(System.currentTimeMillis());
        userErrorResponse.setLocalDateTime(LocalDateTime.now());
        return new ResponseEntity<>(userErrorResponse, HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<UserErrorResponse> handleExceptions(MethodArgumentNotValidException exception) {

        UserErrorResponse userErrorResponse = new UserErrorResponse();
        userErrorResponse.setMessage(exception.getMessage());
        userErrorResponse.setStatus(HttpStatus.BAD_REQUEST.value());
        userErrorResponse.setTimestamp(System.currentTimeMillis());
        userErrorResponse.setLocalDateTime(LocalDateTime.now());
        return new ResponseEntity<>(userErrorResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<UserErrorResponse> handleException(Exception exception){
        log.error(exception.getMessage());
        log.error(exception.toString());

        UserErrorResponse userErrorResponse = new UserErrorResponse();
        userErrorResponse.setMessage(exception.getMessage());
        userErrorResponse.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.value());
        userErrorResponse.setTimestamp(System.currentTimeMillis());
        userErrorResponse.setLocalDateTime(LocalDateTime.now());

        return new ResponseEntity<>(userErrorResponse, HttpStatus.INTERNAL_SERVER_ERROR);

    }


}
