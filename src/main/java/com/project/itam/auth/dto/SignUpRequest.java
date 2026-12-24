package com.project.itam.auth.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SignUpRequest {

    @NotBlank(message = "이메일을 입력하세요.")
    @Email(message = "이메일 형식이 아닙니다.")
    @Size(max = 255, message = "이메일은 255자까지 입력할 수 있습니다.")
    private String email;

    @NotBlank(message = "사번을 입력하세요.")
    private String empNo;

    @NotBlank(message = "비밀번호를 입력하세요.")
    @Size(min = 8, max = 100, message = "비밀번호는 8~100자로 입력하세요.")
    private String password;

    @NotBlank(message = "이름을 입력하세요.")
    @Size(max = 100, message = "이름은 100자까지 입력할 수 있습니다.")
    private String userNm;

    @NotNull(message = "소속을 선택하세요.")
    private Long groupId;
}
