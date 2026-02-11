package com.example.wallet.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class ApiResponse<T> {

    private LocalDateTime timestamp;
    private boolean success;
    private T data;
    private String error;

    public static <T> ApiResponse<T> success(T data){
        return new ApiResponse<>(
                LocalDateTime.now(),
                true,
                data,
                null
        );
    }

    public static <T> ApiResponse<T> failure(String error){
        return new ApiResponse<>(
                LocalDateTime.now(),
                false,
                null,
                error
        );
    }
}
