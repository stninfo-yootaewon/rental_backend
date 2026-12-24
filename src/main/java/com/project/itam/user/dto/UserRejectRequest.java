package com.project.itam.user.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserRejectRequest {

    @NotNull(message = "사용자를 선택하세요.")
    private Long userId;

    @NotBlank(message = "반려 사유를 입력하세요.")
    @Size(max = 500, message = "반려 사유는 500자까지 입력할 수 있습니다.")
    private String rejectRsn;
}
