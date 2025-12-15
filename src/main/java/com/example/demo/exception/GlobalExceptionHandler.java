package com.example.demo.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Arrays;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UserNameAlreadyExistException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public void userNameAlreadyExistExceptionHandler( UserNameAlreadyExistException e){

        System.out.println(Arrays.toString(e.getStackTrace()));

    }
}
