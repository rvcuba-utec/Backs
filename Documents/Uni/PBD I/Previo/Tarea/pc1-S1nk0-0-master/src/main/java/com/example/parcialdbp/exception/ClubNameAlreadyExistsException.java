package com.example.parcialdbp.exception;

public class ClubNameAlreadyExistsException extends RuntimeException {
    public ClubNameAlreadyExistsException(String message) {
        super(message);
    }
}
