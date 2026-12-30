package com.project.itam.common;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

// 에러마다 상태 코드와 화면에 보여줄 메시지를 모아둔다
@Getter
@RequiredArgsConstructor
public enum CommonErrorCode implements ErrorCode {

    BAD_REQUEST(HttpStatus.BAD_REQUEST, "잘못된 요청입니다."),
    LOGIN_REQUIRED(HttpStatus.UNAUTHORIZED, "로그인이 필요합니다."),
    ADMIN_ONLY(HttpStatus.FORBIDDEN, "관리자만 사용할 수 있습니다."),
    SERVER_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "서버 오류가 발생했습니다."),

    DUPLICATE_EMAIL(HttpStatus.CONFLICT, "이미 가입된 이메일입니다."),
    DUPLICATE_EMP_NO(HttpStatus.CONFLICT, "이미 가입된 사번입니다."),
    GROUP_NOT_FOUND(HttpStatus.BAD_REQUEST, "존재하지 않는 소속입니다."),
    LOGIN_FAILED(HttpStatus.UNAUTHORIZED, "아이디 또는 비밀번호가 올바르지 않습니다."),
    USER_NOT_ACTIVE(HttpStatus.UNAUTHORIZED, "가입 승인 대기 중이거나 사용이 중지된 계정입니다. 관리자에게 문의하세요."),
    USER_REJECT(HttpStatus.UNAUTHORIZED, "가입 신청이 반려되었습니다. 관리자에게 문의하세요."),
    USER_NOT_FOUND(HttpStatus.NOT_FOUND, "사용자를 찾을 수 없습니다."),

    MODEL_NOT_FOUND(HttpStatus.NOT_FOUND, "모델을 찾을 수 없습니다."),
    MODEL_IN_USE(HttpStatus.CONFLICT, "장비가 등록된 모델은 삭제할 수 없습니다."),
    EQUIPMENT_NOT_FOUND(HttpStatus.NOT_FOUND, "장비를 찾을 수 없습니다."),
    DUPLICATE_ASSET_NO(HttpStatus.CONFLICT, "이미 사용 중인 자산번호입니다."),
    EQUIPMENT_IN_USE(HttpStatus.CONFLICT, "대여 중이거나 수리 중인 장비는 폐기할 수 없습니다."),
    INVALID_RENTAL_PERIOD(HttpStatus.BAD_REQUEST, "대여 기간은 오늘부터 최대 14일까지 선택할 수 있습니다."),
    RENTAL_ALREADY_PROCESSED(HttpStatus.CONFLICT, "이미 처리되었거나 취소된 신청입니다."),
    RENTAL_UNAVAILABLE(HttpStatus.CONFLICT, "대여할 수 없는 장비가 있습니다. (대여 중, 수리 중, 기간 겹침)");

    private final HttpStatus status;
    private final String message;
}
