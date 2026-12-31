package com.example.workshop.staff;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.assertj.MockMvcTester;

@SpringBootTest
@AutoConfigureMockMvc
class WhoMayDoWhatTest {

    private static final String TOM = """
            {"username":"tom","password":"only-for-this-test","role":"MECHANIC"}""";

    @Autowired
    MockMvcTester mvc;

    @Test
    @WithMockUser(roles = "MECHANIC")
    void aMechanicCannotAddStaff() {
        assertThat(mvc.post().uri("/staff").with(csrf())
                .contentType(MediaType.APPLICATION_JSON).content(TOM)).hasStatus(403);
    }

    @Test
    @WithMockUser(roles = "OWNER")
    void theOwnerCanAndNeverSeesTheHash() {
        assertThat(mvc.post().uri("/staff").with(csrf())
                .contentType(MediaType.APPLICATION_JSON).content(TOM))
                .hasStatus(201)
                .bodyText().doesNotContain("password");
    }

    @Test
    void aCustomerNeedsOnlyTheCode() {
        assertThat(mvc.get().uri("/status/UNKNOWN222")).hasStatus(404);
        assertThat(mvc.get().uri("/repairs")).hasStatus(401);
    }
}
