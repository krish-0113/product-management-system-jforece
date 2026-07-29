package com.krish.product_management.exception;

import lombok.Data;

import java.time.LocalDateTime;


@Data
public class ErrorResponse {
    private LocalDateTime dateTime;
    private int status;
    private String message;

    public ErrorResponse(LocalDateTime now, int value, String reasonPhrase, String message) {
    }
}
