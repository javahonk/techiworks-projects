package com.example.workshop;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestBuilders.formLogin;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.assertj.MockMvcTester;

@SpringBootTest(properties = "OWNER_PASSWORD=only-for-this-test")
@AutoConfigureMockMvc
class WorkshopApplicationTests {

    @Autowired
    MockMvcTester mvc;

    @Test
    void aReceivedBikeCanBeFoundAgain() {
        var login = mvc.perform(formLogin().user("owner").password("only-for-this-test"));
        assertThat(login).hasStatus(302).hasRedirectedUrl("/");
        var session = (MockHttpSession) login.getRequest().getSession();

        var created = mvc.post().uri("/repairs").session(session).with(csrf())
                .contentType(MediaType.APPLICATION_JSON).content("""
                        {"bike":"Red city bike","problem":"Brake squeaks",
                         "customer":"Ann Miller","phone":"555 0101"}""").exchange();
        assertThat(created).hasStatus(201);

        String address = created.getResponse().getHeader("Location");
        assertThat(mvc.get().uri(address).session(session))
                .hasStatusOk()
                .bodyJson().extractingPath("$.repair.bike").isEqualTo("Red city bike");
    }

    @Test
    void aWrongPasswordDoesNotOpenTheDoor() {
        assertThat(mvc.perform(formLogin().user("owner").password("wrong")))
                .hasStatus(302).hasRedirectedUrl("/login?error");
    }
}
