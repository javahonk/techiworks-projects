package com.example.workshop;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Map;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.test.web.servlet.client.RestTestClient;

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@AutoConfigureRestTestClient
class WorkshopApplicationTests {

    @Autowired
    RestTestClient client;

    @Test
    void aReceivedBikeCanBeFoundAgain() {
        var address = client.post().uri("/repairs")
                .body(Map.of("bike", "Red city bike", "problem", "Brake squeaks",
                        "customer", "Ann Miller", "phone", "555 0101"))
                .exchange()
                .expectStatus().isCreated()
                .returnResult().getResponseHeaders().getLocation();

        assertThat(address).isNotNull();
        client.get().uri(address.getPath())
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.repair.bike").isEqualTo("Red city bike")
                .jsonPath("$.repair.state").isEqualTo("RECEIVED");
    }
}
