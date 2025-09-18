package com.backend.response;

import lombok.Data;

@Data
public class ApiResponse {
    private String message;
    private Object data;

    public ApiResponse(String message) {
        System.out.println("- " + message);
        this.message = message;
    }

    public ApiResponse(String message, Object data) {
        System.out.println("- " + message);
        this.message = message;
        this.data = data;
    }
}
