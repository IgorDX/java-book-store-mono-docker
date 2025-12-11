package com.igor_dx.booknetwork.enums;

import lombok.Getter;
import org.springframework.http.HttpStatus;

public enum BusinessErrorCodes {
    NO_CODE(501, HttpStatus.NOT_IMPLEMENTED, "No code"),
    INCORRECT_CURRENT_PASSWORD(400, HttpStatus.BAD_REQUEST, "Incorrect password"),
    NEW_PASSWORD_DOES_NOT_MATCH(400, HttpStatus.BAD_REQUEST, "New password doesn't match"),

    ACCOUNT_LOCKED(403, HttpStatus.FORBIDDEN, "Account locked"),
    ACCOUNT_DISABLED(403, HttpStatus.FORBIDDEN, "Account disabled"),
    BAD_CREDENTIALS(401, HttpStatus.FORBIDDEN, "Bad credentials"),
    ;
    @Getter
    private final int code;
    @Getter
    private final String description;
    @Getter
    private final HttpStatus httpStatus;

    BusinessErrorCodes(int code, HttpStatus httpStatus, String description) {
        this.code = code;
        this.description = description;
        this.httpStatus = httpStatus;
    }
}
