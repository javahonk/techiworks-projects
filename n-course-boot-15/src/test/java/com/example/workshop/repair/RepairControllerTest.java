package com.example.workshop.repair;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;

import com.example.workshop.SecurityRules;
import java.time.Instant;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithAnonymousUser;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.assertj.MockMvcTester;

@WebMvcTest(RepairController.class)
@Import(SecurityRules.class)
@WithMockUser
class RepairControllerTest {

    @Autowired
    MockMvcTester mvc;

    @MockitoBean
    RepairService service;

    @Test
    void answers201WithTheAddressOfTheNewRepair() {
        when(service.receive(any())).thenReturn(new RepairView(7, "Cargo bike", "Flat tyre",
                "Ann Miller", "555 0101", RepairState.RECEIVED, Instant.EPOCH, "TESTCODE22", 0));

        assertThat(mvc.post().uri("/repairs").with(csrf())
                .contentType(MediaType.APPLICATION_JSON).content("""
                {"bike":"Cargo bike","problem":"Flat tyre",
                 "customer":"Ann Miller","phone":"555 0101"}"""))
                .hasStatus(201)
                .hasHeader("Location", "/repairs/7");
    }

    @Test
    void answers400AndNamesTheField() {
        assertThat(mvc.post().uri("/repairs").with(csrf())
                .contentType(MediaType.APPLICATION_JSON).content("""
                {"bike":"","problem":"Flat tyre",
                 "customer":"Ann Miller","phone":"555 0101"}"""))
                .hasStatus(400)
                .bodyJson().extractingPath("$.fields.bike").isEqualTo("must not be blank");

        verify(service, never()).receive(any());
    }

    @Test
    @WithAnonymousUser
    void answers401WithoutLogin() {
        assertThat(mvc.get().uri("/repairs/1")).hasStatus(401);
    }

    @Test
    void answers403WithoutTheCsrfToken() {
        assertThat(mvc.post().uri("/repairs").contentType(MediaType.APPLICATION_JSON).content("{}"))
                .hasStatus(403);
    }

    @Test
    void answers404ForAnUnknownNumber() {
        when(service.get(9)).thenThrow(new RepairNotFoundException(9));

        assertThat(mvc.get().uri("/repairs/9")).hasStatus(404);
    }
}
