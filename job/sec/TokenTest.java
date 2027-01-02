package com.example.orders;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(Orders.class)
@Import({SecurityConfig.class, TokenFilter.class})
class TokenTest {
    @Autowired
    MockMvc mvc;

    @Test
    void goodToken() throws Exception {
        mvc.perform(get("/admin/orders").header("Authorization", "Bearer good")).andExpect(status().isOk());
    }

    @Test
    void noToken() throws Exception {
        mvc.perform(get("/admin/orders")).andExpect(status().isForbidden());
    }
}
