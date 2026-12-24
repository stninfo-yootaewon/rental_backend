package com.project.itam.group;

import com.project.itam.group.dto.GroupResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GroupService {

    private final GroupMapper groupMapper;

    public List<GroupResponse> getGroups() {
        return groupMapper.findAll();
    }
}
