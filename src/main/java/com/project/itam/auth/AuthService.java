package com.project.itam.auth;

import com.project.itam.auth.dto.LoginRequest;
import com.project.itam.auth.dto.SignUpRequest;
import com.project.itam.config.BusinessException;
import com.project.itam.config.CommonErrorCode;
import com.project.itam.group.GroupMapper;
import com.project.itam.group.dto.GroupResponse;
import com.project.itam.user.User;
import com.project.itam.user.UserMapper;
import com.project.itam.user.dto.UserResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserMapper userMapper;
    private final GroupMapper groupMapper;
    private final PasswordEncoder passwordEncoder;

    public UserResponse signUp(SignUpRequest req) {

        // 이메일 중복 체크
        if(userMapper.existsByEmail(req.getEmail())) {
            throw new BusinessException(CommonErrorCode.DUPLICATE_EMAIL);
        }

        // 사번 중복 체크
        if(userMapper.existsByEmpNo(req.getEmpNo())){
            throw new BusinessException(CommonErrorCode.DUPLICATE_EMP_NO);
        }

        // 존재하는 소속인지 체크
        GroupResponse group = groupMapper.findById(req.getGroupId());
        if(group == null) {
            throw new BusinessException(CommonErrorCode.GROUP_NOT_FOUND);
        }

        User user = new User();
        user.setEmpNo(req.getEmpNo());
        user.setEmail(req.getEmail());
        user.setPassword(passwordEncoder.encode(req.getPassword()));
        user.setUserNm(req.getUserNm());
        user.setGroupId(group.getGroupId());
        user.setDeptNm(group.getGroupNm());
        userMapper.insert(user);

        return getUser(user.getUserId());
    }

    public UserResponse login(LoginRequest req) {
        User user = userMapper.findByEmail(req.getEmail());
        if (user == null) {
            throw new BusinessException(CommonErrorCode.LOGIN_FAILED);
        }

        // 암호화할 때마다 값이 달라서 equals 말고 matches 로 비교
        if (!passwordEncoder.matches(req.getPassword(), user.getPassword())) {
            throw new BusinessException(CommonErrorCode.LOGIN_FAILED);
        }

        // 반려된 사용자는 반려 사유를 같이 보여준다
        if ("REJECTED".equals(user.getStatusCd())) {
            String message = CommonErrorCode.USER_REJECT.getMessage() + " 사유: " + user.getRejectRsn();
            throw new BusinessException(CommonErrorCode.USER_REJECT, message);
        }

        // 관리자 승인 전이면 로그인 불가
        if (!"ACTIVE".equals(user.getStatusCd())) {
            throw new BusinessException(CommonErrorCode.USER_NOT_ACTIVE);
        }

        return new UserResponse(user);
    }

    public UserResponse getUser(Long userId) {
        User user = userMapper.findById(userId);
        if (user == null) {
            throw new BusinessException(CommonErrorCode.USER_NOT_FOUND);
        }
        return new UserResponse(user);
    }
}
