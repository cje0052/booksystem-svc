package com.cje0052.booksystem.exception;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ErrorResponse {
    int status;
    String message;
    LocalDateTime timestamp;

    public ErrorResponse(int status, String message, LocalDateTime timestamp) {
        this.status = status;
        this.message = message;
        this.timestamp = timestamp;
    }
}
