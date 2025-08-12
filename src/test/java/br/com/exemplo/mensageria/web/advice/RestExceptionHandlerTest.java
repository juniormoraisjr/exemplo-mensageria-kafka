package br.com.exemplo.mensageria.web.advice;

import static org.assertj.core.api.Assertions.assertThat;

import java.lang.reflect.Method;
import java.util.Set;
import java.util.stream.Collectors;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.core.MethodParameter;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.messaging.handler.annotation.support.MethodArgumentNotValidException;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;

import br.com.exemplo.mensageria.domain.exception.KafkaSendException;
import br.com.exemplo.mensageria.shared.dto.response.ApiErrorResponse;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;

class RestExceptionHandlerTest {

	private final RestExceptionHandler handler = new RestExceptionHandler();

	private static Validator validator;

	@BeforeAll
	static void setUpValidator() {
		ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
		validator = factory.getValidator();
	}

	// Método fictício apenas para obter um MethodParameter válido
	@SuppressWarnings("unused")
	private void dummyMethodForValidation(@jakarta.validation.Valid DummyBean bean) {
	}

	private MethodParameter getDummyMethodParameter() throws NoSuchMethodException {
		Method m = this.getClass().getDeclaredMethod("dummyMethodForValidation", DummyBean.class);
		return new MethodParameter(m, 0);
	}

	// Bean simples com constraints para gerar violações
	private record DummyBean(@jakarta.validation.constraints.NotBlank(message = "campo1 obrigatório") String field1,
			@jakarta.validation.constraints.Size(min = 3, message = "min 3 chars") String field2) {
	}

	@Test
	void shouldReturn400ForMethodArgumentNotValid_withJoinedFieldErrors() throws Exception {
		DummyBean target = new DummyBean("", "ab");
		BindingResult binding = new BeanPropertyBindingResult(target, "dummyBean");
		binding.addError(new FieldError("dummyBean", "field1", "campo1 obrigatório"));
		binding.addError(new FieldError("dummyBean", "field2", "min 3 chars"));

		MethodArgumentNotValidException ex = new MethodArgumentNotValidException(null, getDummyMethodParameter(),
				binding);

		ResponseEntity<ApiErrorResponse> response = handler.handleValidation(ex);

		assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
		ApiErrorResponse body = response.getBody();
		assertThat(body).isNotNull();
		assertThat(body.error()).isEqualTo("error");
		assertThat(body.timestamp()).isNotNull();
		assertThat(body.message()).contains("field1: campo1 obrigatório");
		assertThat(body.message()).contains("field2: min 3 chars");
		assertThat(body.message()).contains("; ");
	}

	@Test
	void shouldReturn400ForMethodArgumentNotValid_withFallbackMessageWhenNoFieldErrors() throws Exception {
		DummyBean target = new DummyBean("ok", "abc");
		BindingResult binding = new BeanPropertyBindingResult(target, "dummyBean");
		MethodArgumentNotValidException ex = new MethodArgumentNotValidException(null, getDummyMethodParameter(),
				binding);

		ResponseEntity<ApiErrorResponse> response = handler.handleValidation(ex);

		assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
		ApiErrorResponse body = response.getBody();
		assertThat(body).isNotNull();
		assertThat(body.message()).isEqualTo("Parâmetros inválidos");
		assertThat(body.error()).isEqualTo("error");
		assertThat(body.timestamp()).isNotNull();
	}

	@Test
	void shouldReturn400ForConstraintViolation_withJoinedMessages() {
		DummyBean invalid = new DummyBean(" ", "ab");
		Set<ConstraintViolation<DummyBean>> violations = validator.validate(invalid);
		assertThat(violations).isNotEmpty();

		ConstraintViolationException ex = new ConstraintViolationException(
				violations.stream().map(v -> (ConstraintViolation<?>) v).collect(Collectors.toSet()));

		ResponseEntity<ApiErrorResponse> response = handler.handleConstraint(ex);

		assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
		ApiErrorResponse body = response.getBody();
		assertThat(body).isNotNull();
		assertThat(body.error()).isEqualTo("error");
		assertThat(body.timestamp()).isNotNull();

		assertThat(body.message()).contains("field1");
		assertThat(body.message()).contains("campo1 obrigatório");
		assertThat(body.message()).contains("field2");
		assertThat(body.message()).contains("min 3 chars");
		assertThat(body.message()).contains("; ");
	}

	@Test
	@SuppressWarnings("deprecation")
	void shouldReturn400ForHttpMessageNotReadable_withDefaultMessage() {
		HttpMessageNotReadableException ex = new HttpMessageNotReadableException("JSON malformado");

		ResponseEntity<ApiErrorResponse> response = handler.handleNotReadable(ex);

		assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
		ApiErrorResponse body = response.getBody();
		assertThat(body).isNotNull();
		assertThat(body.error()).isEqualTo("error");
		assertThat(body.message()).isEqualTo("Payload inválido ou malformado");
		assertThat(body.timestamp()).isNotNull();
	}

	@Test
	void shouldReturn503ForKafkaSendException_withExceptionMessage() {
		KafkaSendException ex = new KafkaSendException("falha ao publicar no Kafka");

		ResponseEntity<ApiErrorResponse> response = handler.handleKafka(ex);

		assertThat(response.getStatusCode()).isEqualTo(HttpStatus.SERVICE_UNAVAILABLE);
		ApiErrorResponse body = response.getBody();
		assertThat(body).isNotNull();
		assertThat(body.error()).isEqualTo("error");
		assertThat(body.message()).isEqualTo("falha ao publicar no Kafka");
		assertThat(body.timestamp()).isNotNull();
	}

	@Test
	void shouldReturn500ForGenericException_withDefaultMessage() {
		Exception ex = new RuntimeException("boom");

		ResponseEntity<ApiErrorResponse> response = handler.handleGeneric(ex);

		assertThat(response.getStatusCode()).isEqualTo(HttpStatus.INTERNAL_SERVER_ERROR);
		ApiErrorResponse body = response.getBody();
		assertThat(body).isNotNull();
		assertThat(body.error()).isEqualTo("error");
		assertThat(body.message()).isEqualTo("Erro interno no servidor");
		assertThat(body.timestamp()).isNotNull();
	}

}