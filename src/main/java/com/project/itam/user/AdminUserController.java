package com.project.itam.user;

import com.project.itam.config.ApiResponse;
import com.project.itam.user.dto.UserApproveRequest;
import com.project.itam.user.dto.UserRejectRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

// 관리자 전용 사용자 관리 API
@RestController
@RequestMapping("/api/admin/users")
@RequiredArgsConstructor
public class AdminUserController {

    private final UserService userService;

    @GetMapping
    public ApiResponse getUsers() {
        return ApiResponse.ok(userService.getUsers());
    }

    @PostMapping("/approve")
    public ApiResponse approveUser(@Valid @RequestBody UserApproveRequest userApproveRequest, @SessionAttribute("userId") Long procUserId){
        userService.approveUser(userApproveRequest, procUserId);
        return ApiResponse.ok("사용자 승인 완료");
    }

    @PostMapping("/reject")
    public ApiResponse rejectUser(@Valid @RequestBody UserRejectRequest userRejectRequest, @SessionAttribute("userId") Long procUserId){
        userService.rejectUser(userRejectRequest, procUserId);
        return ApiResponse.ok("사용자 반려 완료");
    }
}
