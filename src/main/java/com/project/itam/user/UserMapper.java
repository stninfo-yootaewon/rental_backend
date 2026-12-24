package com.project.itam.user;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface UserMapper {
    User findByEmail(@Param("email") String email);

    User findById(@Param("userId") Long userId);

    List<User> findAll();

    boolean existsByEmail(@Param("email") String email);

    boolean existsByEmpNo(@Param("empNo") String empNo);

    int insert(User user);

    void approveUser(@Param("userId") Long userId, @Param("roleCd") String roleCd, @Param("procUserId") Long procUserId);

    void rejectUser(@Param("userId") Long userId, @Param("rejectRsn") String rejectRsn, @Param("procUserId") Long procUserId);
}
