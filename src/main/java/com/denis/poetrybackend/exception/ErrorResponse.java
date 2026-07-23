package com.denis.poetrybackend.exception;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.Map;

@Getter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ErrorResponse {

    private final LocalDateTime timestamp;

    private final int status;

    private final String message;

    private final Map<String, String> errors;

    public ErrorResponse(int status,
                         String message,
                         Map<String, String> errors) {

        this.timestamp = LocalDateTime.now();
        this.status = status;
        this.message = message;
        this.errors = errors;
    }

}