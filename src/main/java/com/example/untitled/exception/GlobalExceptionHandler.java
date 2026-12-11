package com.example.untitled.exception;

import com.example.untitled.exception.custom.UserNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;


@RestControllerAdvice
@RequiredArgsConstructor
@Slf4j
public class GlobalExceptionHandler {

    private final ErrorService errorDto = new ErrorService();

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDto> exception (Exception exception) {

        log.error(exception.getMessage());
        return ResponseEntity.status(500).body(errorDto.totalError(exception));
    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ErrorDto> userNotFound (UserNotFoundException exception) {

        log.error(exception.getMessage());
        return ResponseEntity.status(404).body(errorDto.userError(exception));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorDto> IncorrectBLRMobileNumber(MethodArgumentNotValidException exception) {

        log.error(exception.getMessage());
        return ResponseEntity.status(400).body(errorDto.methodArgumentNotValid(exception));
    }



}
