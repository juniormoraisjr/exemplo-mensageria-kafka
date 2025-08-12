package br.com.exemplo.mensageria.web.v1.controller.dto.response;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.Instant;

import org.junit.jupiter.api.Test;

class EmailSendResponseTest {

	@Test
	void shouldStoreValuesCorrectly() {
		String message = "Mensagem enviada com sucesso";
		Object email = new Object();
		Instant now = Instant.now();

		EmailSendResponse response = new EmailSendResponse(message, email, now);

		assertThat(response.message()).isEqualTo(message);
		assertThat(response.email()).isSameAs(email);
		assertThat(response.timestamp()).isEqualTo(now);
	}

	@Test
	void shouldBeEqualWhenValuesAreTheSame() {
		String message = "Mensagem enviada com sucesso";
		Object email = new Object();
		Instant now = Instant.now();

		EmailSendResponse r1 = new EmailSendResponse(message, email, now);
		EmailSendResponse r2 = new EmailSendResponse(message, email, now);

		assertThat(r1).isEqualTo(r2).hasSameHashCodeAs(r2);
	}

	@Test
	void shouldNotBeEqualWhenValuesDiffer() {
		EmailSendResponse r1 = new EmailSendResponse("msg1", new Object(), Instant.now());
		EmailSendResponse r2 = new EmailSendResponse("msg2", new Object(), Instant.now());

		assertThat(r1).isNotEqualTo(r2);
	}

	@Test
	void shouldReturnToStringWithAllFields() {
		EmailSendResponse response = new EmailSendResponse("msg", new Object(), Instant.now());

		String toString = response.toString();

		assertThat(toString).contains("msg");
		assertThat(toString).contains("timestamp");
	}

}