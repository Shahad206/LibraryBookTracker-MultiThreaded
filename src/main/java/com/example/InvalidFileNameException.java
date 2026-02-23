package com.example;

public class InvalidFileNameException extends BookCatalogException {
    public InvalidFileNameException(String message) {
        super(message);
    }
}