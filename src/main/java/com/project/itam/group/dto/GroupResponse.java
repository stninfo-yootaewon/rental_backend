package com.project.itam.group.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GroupResponse {
    private Long groupId;
    private String groupNm;
    private Long upperGroupId;
}
