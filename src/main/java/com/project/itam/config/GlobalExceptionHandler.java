package com.project.itam.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

//https://mangkyu.tistory.com/205
//https://velog.io/@woosim34/RestControllerAdvice%EB%A5%BC-%EC%9D%B4%EC%9A%A9%ED%95%9C-%EC%98%88%EC%99%B8%EC%B2%98%EB%A6%AC
//@RestControllerAdvice을 통해 예외를 전역적으로 처리 가능
//응답에 대한 형식은 ApiResponse에 맞춤

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    // 우리가 직접 던진 예외 (BusinessException 포함)
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<ApiResponse> handleStatus(ResponseStatusException e) {
        return ResponseEntity.status(e.getStatusCode()).body(ApiResponse.fail(e.getReason()));
    }

    // 입력값 검증(@Valid) 실패
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse> handleValid(MethodArgumentNotValidException e) {
        return ResponseEntity.status(400).body(ApiResponse.fail(e.getFieldError().getDefaultMessage()));
    }

    // 나머지 전부
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse> handleException(Exception e) {
        log.error("서버 오류", e);
        return ResponseEntity.status(500).body(ApiResponse.fail(CommonErrorCode.SERVER_ERROR.getMessage()));
    }
}
