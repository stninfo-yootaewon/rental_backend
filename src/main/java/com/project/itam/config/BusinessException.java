package com.project.itam.config;

import org.springframework.web.server.ResponseStatusException;

// 에러 코드만 넘기면 상태 코드와 메시지가 같이 담기는 예외
public class BusinessException extends ResponseStatusException {

    public BusinessException(ErrorCode errorCode) {
        super(errorCode.getStatus(), errorCode.getMessage());
    }

    // 메시지를 직접 넣고 싶을 때
    public BusinessException(ErrorCode errorCode, String message) {
        super(errorCode.getStatus(), message);
    }
}
