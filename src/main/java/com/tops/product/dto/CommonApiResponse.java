package com.tops.product.dto;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CommonApiResponse<T> {

	private boolean success;

    private int status;

    private String message;

    private LocalDateTime timestamp;

    private T data;
    

    public static <T> CommonApiResponse<T> success(String message, T data) {

        return new CommonApiResponse<>(
                true,
                HttpStatus.OK.value(),
                message,
                LocalDateTime.now(),
                data);

    }

    public static <T> CommonApiResponse<T> created(String message, T data) {

        return new CommonApiResponse<>(
                true,
                HttpStatus.CREATED.value(),
                message,
                LocalDateTime.now(),
                data);

    }

    public static <T> CommonApiResponse<T> failure(
            HttpStatus status,
            String message,
            T data) {

        return new CommonApiResponse<>(
                false,
                status.value(),
                message,
                LocalDateTime.now(),
                data);

    }
    
}
