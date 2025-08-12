package br.com.exemplo.mensageria.shared.dto.response;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.Instant;

import org.junit.jupiter.api.Test;

class ApiErrorResponseTest {

	@Test
	void shouldStoreValuesCorrectly() {
		String error = "error";
		String message = "Invalid payload";
		Instant now = Instant.now();

		ApiErrorResponse response = new ApiErrorResponse(error, message, now);

		assertThat(response.error()).isEqualTo(error);
		assertThat(response.message()).isEqualTo(message);
		assertThat(response.timestamp()).isEqualTo(now);
	}

	@Test
	void shouldBeEqualWhenAllFieldsMatch() {
		String error = "error";
		String message = "Invalid payload";
		Instant now = Instant.now();

		ApiErrorResponse r1 = new ApiErrorResponse(error, message, now);
		ApiErrorResponse r2 = new ApiErrorResponse(error, message, now);

		assertThat(r1).isEqualTo(r2);
		assertThat(r1).hasSameHashCodeAs(r2);
	}

	@Test
	void shouldNotBeEqualWhenAnyFieldDiffers() {
		ApiErrorResponse base = new ApiErrorResponse("error", "msg", Instant.now());

		assertThat(base).isNotEqualTo(new ApiErrorResponse("different", "msg", base.timestamp()));
		assertThat(base).isNotEqualTo(new ApiErrorResponse("error", "other", base.timestamp()));
		assertThat(base).isNotEqualTo(new ApiErrorResponse("error", "msg", base.timestamp().plusSeconds(1)));
	}

	@Test
	void shouldContainFieldsInToString() {
		ApiErrorResponse response = new ApiErrorResponse("error", "Invalid payload", Instant.now());

		String s = response.toString();
		assertThat(s).contains("error");
		assertThat(s).contains("Invalid payload");
		assertThat(s).contains("timestamp");
	}

}