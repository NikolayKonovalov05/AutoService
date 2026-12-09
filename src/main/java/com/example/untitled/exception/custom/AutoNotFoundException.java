package com.example.untitled.exception.custom;

public class AutoNotFoundException extends RuntimeException {
    public AutoNotFoundException(String message) {
        super(message);
    }
}

