package com.igor_dx.booknetwork.exception;

public class TokenNotFoundException extends Exception {
    public TokenNotFoundException() {
        super("Token not found"); // Сообщение по умолчанию
    }
    public TokenNotFoundException(String message) {
        super(message);
    }
}
