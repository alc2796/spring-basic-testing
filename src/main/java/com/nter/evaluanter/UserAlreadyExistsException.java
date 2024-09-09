package com.nter.evaluanter;

import lombok.Getter;

@Getter
public class UserAlreadyExistsException extends RuntimeException {
    private final String message;

    public UserAlreadyExistsException(String message) {
        super(message);
        this.message = message;
    }
}
