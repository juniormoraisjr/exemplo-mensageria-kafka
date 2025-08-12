package br.com.exemplo.mensageria.web.v1.controller.dto.response;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.Instant;

import org.junit.jupiter.api.Test;

class HealthResponseTest {

	@Test
	void shouldStoreValuesCorrectly() {
		String status = "UP";
		String service = "Message Service";
		Instant now = Instant.now();

		HealthResponse response = new HealthResponse(status, service, now);

		assertThat(response.status()).isEqualTo(status);
		assertThat(response.service()).isEqualTo(service);
		assertThat(response.timestamp()).isEqualTo(now);
	}

	@Test
	void shouldBeEqualWhenValuesAreTheSame() {
		String status = "UP";
		String service = "Message Service";
		Instant now = Instant.now();

		HealthResponse r1 = new HealthResponse(status, service, now);
		HealthResponse r2 = new HealthResponse(status, service, now);

		assertThat(r1).isEqualTo(r2).hasSameHashCodeAs(r2);
	}

	@Test
	void shouldNotBeEqualWhenValuesDiffer() {
		HealthResponse r1 = new HealthResponse("UP", "Service A", Instant.now());
		HealthResponse r2 = new HealthResponse("DOWN", "Service B", Instant.now());

		assertThat(r1).isNotEqualTo(r2);
	}

	@Test
	void shouldReturnToStringWithAllFields() {
		HealthResponse response = new HealthResponse("UP", "Message Service", Instant.now());

		String toString = response.toString();

		assertThat(toString).contains("UP");
		assertThat(toString).contains("Message Service");
		assertThat(toString).contains("timestamp");
	}

}