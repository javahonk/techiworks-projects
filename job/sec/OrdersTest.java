package com.example.orders;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(Orders.class)
@Import(SecurityConfig.class)
class OrdersTest {
    @Autowired
    MockMvc mvc;

    @Test
    @WithMockUser(roles = "ADMIN")
    void adminSeesAll() throws Exception {
        mvc.perform(get("/admin/orders")).andExpect(status().isOk());
    }

    @Test
    @WithMockUser
    void userIsRefused() throws Exception {
        mvc.perform(get("/admin/orders")).andExpect(status().isForbidden());
    }

    @Test
    void strangerMustLogIn() throws Exception {
        mvc.perform(get("/orders")).andExpect(status().isUnauthorized());
    }
}
