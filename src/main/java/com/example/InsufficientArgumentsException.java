package com.example;

public class InsufficientArgumentsException extends BookCatalogException {
    public InsufficientArgumentsException(String message) {
        super(message);
    }
}