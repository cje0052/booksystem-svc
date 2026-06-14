package com.cje0052.booksystem.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // No longer needed since we are annotating BookNotFoundException class
    // with response status
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleBookNotFound(BookNotFoundException exception){
        return new ErrorResponse(404, exception.getMessage(), LocalDateTime.now());
    }
}
