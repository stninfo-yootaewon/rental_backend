package com.project.itam.interceptor;

import com.project.itam.config.SecurityConfig;
import com.project.itam.group.GroupMapper;
import com.project.itam.group.dto.GroupResponse;
import com.project.itam.user.AdminUserController;
import com.project.itam.user.User;
import com.project.itam.user.UserMapper;
import com.project.itam.user.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(AdminUserController.class)
@Import({SecurityConfig.class, UserService.class})
class AdminInterceptorTest {

    @Autowired
    private MockMvc mvc;

    @MockitoBean
    private UserMapper userMapper;

    @MockitoBean
    private GroupMapper groupMapper;

    private User user(String role, String status) {
        User user = new User();
        user.setUserId(1L);
        user.setPassword("hash");
        user.setRoleCd(role);
        user.setStatusCd(status);
        when(userMapper.findById(1L)).thenReturn(user);
        when(userMapper.findAll()).thenReturn(List.of(user));
        return user;
    }

    @Test
    void 비로그인은_401() throws Exception {
        mvc.perform(get("/api/admin/users"))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.error").value("로그인이 필요합니다."));
    }

    @Test
    void 일반_사용자는_403() throws Exception {
        user("USER", "ACTIVE");
        mvc.perform(get("/api/admin/users").sessionAttr("userId", 1L))
                .andExpect(status().isForbidden())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.error").value("관리자만 사용할 수 있습니다."));
    }

    @Test
    void 중지된_관리자는_403() throws Exception {
        user("ADMIN", "INACTIVE");
        mvc.perform(get("/api/admin/users").sessionAttr("userId", 1L))
                .andExpect(status().isForbidden())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.error").value("관리자만 사용할 수 있습니다."));
    }

    @Test
    void 관리자는_목록_조회_가능하고_비밀번호는_없다() throws Exception {
        user("ADMIN", "ACTIVE");
        mvc.perform(get("/api/admin/users").sessionAttr("userId", 1L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data[0].userId").value(1))
                .andExpect(jsonPath("$.data[0].password").doesNotExist());
    }

    private void group(Long id, String name, Long upperId) {
        GroupResponse group = new GroupResponse();
        group.setGroupId(id);
        group.setGroupNm(name);
        group.setUpperGroupId(upperId);
        when(groupMapper.findById(id)).thenReturn(group);
    }

    @Test
    void 소속은_상위_조직까지_모두_나온다() throws Exception {
        user("ADMIN", "ACTIVE").setGroupId(3L);
        group(1L, "본부", null);
        group(2L, "부서", 1L);
        group(3L, "팀", 2L);
        mvc.perform(get("/api/admin/users").sessionAttr("userId", 1L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data[0].deptNm").value("본부 > 부서 > 팀"));
    }
}
