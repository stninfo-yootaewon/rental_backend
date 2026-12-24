package com.project.itam.user;

import com.project.itam.group.GroupMapper;
import com.project.itam.group.dto.GroupResponse;
import com.project.itam.user.dto.UserApproveRequest;
import com.project.itam.user.dto.UserRejectRequest;
import com.project.itam.user.dto.UserResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserMapper userMapper;
    private final GroupMapper groupMapper;

    // 사용자 목록 조회
    public List<UserResponse> getUsers() {
        List<UserResponse> result = new ArrayList<>();
        for (User user : userMapper.findAll()) {
            if (user.getGroupId() != null) {
                user.setDeptNm(getGroupPath(user.getGroupId()));
            }
            result.add(new UserResponse(user));
        }
        return result;
    }

    // 상위 조직까지 합친 이름을 만든다
    private String getGroupPath(Long groupId) {
        GroupResponse group = groupMapper.findById(groupId);
        if (group.getUpperGroupId() == null) {
            return group.getGroupNm();
        }
        return getGroupPath(group.getUpperGroupId()) + " > " + group.getGroupNm();
    }

    public void approveUser(UserApproveRequest userApproveRequest, Long procUserId){
        userMapper.approveUser(userApproveRequest.getUserId(), userApproveRequest.getRoleCd(), procUserId);
    }

    public void rejectUser(UserRejectRequest userRejectRequest, Long procUserId){
        userMapper.rejectUser(userRejectRequest.getUserId(), userRejectRequest.getRejectRsn(), procUserId);
    }
}
