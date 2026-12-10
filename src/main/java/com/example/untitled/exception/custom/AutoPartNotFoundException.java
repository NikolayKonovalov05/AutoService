package com.example.untitled.exception.custom;

public class AutoPartNotFoundException extends RuntimeException {
    public AutoPartNotFoundException(String message) {
        super(message);
    }
}
