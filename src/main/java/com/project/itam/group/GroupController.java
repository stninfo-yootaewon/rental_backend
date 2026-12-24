package com.project.itam.group;

import com.project.itam.config.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class GroupController {

    private final GroupService groupService;

    @GetMapping("/group")
    public ApiResponse getGroups() {
        return ApiResponse.ok(groupService.getGroups());
    }
}
