package com.project.itam.config;

import lombok.AllArgsConstructor;
import lombok.Getter;

// 모든 API 의 응답 모양: { success, data, error }
@Getter
@AllArgsConstructor
public class ApiResponse {

    private boolean success;
    private Object data;
    private String error;

    // 성공
    public static ApiResponse ok(Object data) {
        return new ApiResponse(true, data, null);
    }

    // 실패
    public static ApiResponse fail(String error) {
        return new ApiResponse(false, null, error);
    }
}
