package com.project.itam.user.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserApproveRequest {

    @NotNull(message = "사용자를 선택하세요.")
    private Long userId;

    @NotBlank(message = "권한을 선택하세요.")
    private String roleCd;
}
