package com.example;

public class DuplicateISBNException extends BookCatalogException {
    public DuplicateISBNException(String message) {
        super(message);
    }
}