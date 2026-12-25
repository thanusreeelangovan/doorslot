package com.doorslot.health;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class HealthControllerUnitTest {

    private final HealthController controller = new HealthController();

    @Test
    void healthResponseContainsServiceIdentityAndUpStatus() {
        var response = controller.health();

        assertThat(response.getStatusCode().is2xxSuccessful()).isTrue();
        assertThat(response.getBody()).containsEntry("status", "UP");
        assertThat(response.getBody()).containsEntry("service", "doorslot-api");
        assertThat(response.getBody()).containsKey("timestamp");
    }
}
