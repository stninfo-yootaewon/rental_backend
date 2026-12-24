package com.project.itam.user.dto;

import com.project.itam.user.User;
import lombok.Getter;

// 화면에 내려줄 유저 정보. 비밀번호는 빼고
@Getter
public class UserResponse {

    private Long userId;
    private String empNo;
    private String email;
    private String userNm;
    private String deptNm;
    private String roleCd;
    private String statusCd;
    private String rejectRsn;
    private Long groupId;

    public UserResponse(User user) {
        this.userId = user.getUserId();
        this.email = user.getEmail();
        this.userNm = user.getUserNm();
        this.deptNm = user.getDeptNm();
        this.roleCd = user.getRoleCd();
        this.statusCd = user.getStatusCd();
        this.groupId = user.getGroupId();
        this.rejectRsn = user.getRejectRsn();
        this.empNo = user.getEmpNo();
    }
}
