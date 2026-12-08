package com.example.untitled.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
public class ExceptionHandler {

    @org.springframework.web.bind.annotation.ExceptionHandler(Exception.class)
    public ErrorDto exception (Exception exception) {
        ErrorDto errorDto = new ErrorDto ();
        errorDto.setMessage(exception.getMessage());
        System.out.println(exception.getCause());
        System.out.println(exception.getMessage());
        log.error(String.valueOf(exception));
        return errorDto;
    }
}
