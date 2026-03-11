package com.rp.SecService.SecurityJwt.Consultas.DTO;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Response<T> {

    private String message;
    private boolean success;
    private T data; 
    private String timestamp;

    public static <T> Response<T> of(String message, boolean success, T data) {
        return Response.<T>builder()
                .message(message)
                .success(success)
                .data(data)
                .timestamp(LocalDateTime.now().toString())
                .build();
    }
}