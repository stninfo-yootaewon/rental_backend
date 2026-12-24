package com.project.itam.user;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
public class User {
    private Long userId;
    private String empNo;
    private String email;
    private String password;
    private String userNm;
    private String deptNm;
    private String roleCd;
    private String statusCd;
    private String rejectRsn;
    private Long groupId;
    private LocalDateTime createDt;
}
