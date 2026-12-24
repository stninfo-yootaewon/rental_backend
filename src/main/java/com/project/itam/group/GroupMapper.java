package com.project.itam.group;

import com.project.itam.group.dto.GroupResponse;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface GroupMapper {
    List<GroupResponse> findAll();

    GroupResponse findById(@Param("groupId") Long groupId);
}
