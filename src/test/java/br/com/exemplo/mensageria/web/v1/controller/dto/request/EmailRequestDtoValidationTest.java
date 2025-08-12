package br.com.exemplo.mensageria.web.v1.controller.dto.request;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Set;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;

class EmailRequestDtoValidationTest {

	private static Validator validator;

	@BeforeAll
	static void setupValidator() {
		ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
		validator = factory.getValidator();
	}

	private Set<ConstraintViolation<EmailRequestDto>> validate(EmailRequestDto dto) {
		return validator.validate(dto);
	}

	@Test
	void shouldBeValidWhenAllFieldsAreCorrect() {
		EmailRequestDto dto = new EmailRequestDto("sender@example.com", "recipient@example.com", "Assunto válido",
				"Corpo do e-mail com mais de 10 caracteres.");

		Set<ConstraintViolation<EmailRequestDto>> violations = validate(dto);
		assertThat(violations).isEmpty();
	}

	@Test
	void shouldFailWhenSenderIsBlank() {
		EmailRequestDto dto = new EmailRequestDto("   ", "recipient@example.com", "Assunto válido",
				"Corpo do e-mail com mais de 10 caracteres.");

		Set<ConstraintViolation<EmailRequestDto>> violations = validate(dto);
		assertThat(violations).isNotEmpty();
		assertThat(violations).anySatisfy(v -> {
			assertThat(v.getPropertyPath().toString()).isEqualTo("sender");
			assertThat(v.getMessage()).isEqualTo("O remetente é obrigatório");
		});
	}

	@Test
	void shouldFailWhenRecipientIsBlank() {
		EmailRequestDto dto = new EmailRequestDto("sender@example.com", "  ", "Assunto válido",
				"Corpo do e-mail com mais de 10 caracteres.");

		Set<ConstraintViolation<EmailRequestDto>> violations = validate(dto);
		assertThat(violations).isNotEmpty();
		assertThat(violations).anySatisfy(v -> {
			assertThat(v.getPropertyPath().toString()).isEqualTo("recipient");
			assertThat(v.getMessage()).isEqualTo("O destinatário é obrigatório");
		});
	}

	@Test
	void shouldFailWhenSubjectIsBlank() {
		EmailRequestDto dto = new EmailRequestDto("sender@example.com", "recipient@example.com", " ",
				"Corpo do e-mail com mais de 10 caracteres.");

		Set<ConstraintViolation<EmailRequestDto>> violations = validate(dto);
		assertThat(violations).isNotEmpty();
		assertThat(violations).anySatisfy(v -> {
			assertThat(v.getPropertyPath().toString()).isEqualTo("subject");
			assertThat(v.getMessage()).isEqualTo("O assunto é obrigatório");
		});
	}

	@Test
	void shouldFailWhenBodyIsBlank() {
		EmailRequestDto dto = new EmailRequestDto("sender@example.com", "recipient@example.com", "Assunto válido",
				"  ");

		Set<ConstraintViolation<EmailRequestDto>> violations = validate(dto);
		assertThat(violations).isNotEmpty();
		assertThat(violations).anySatisfy(v -> {
			assertThat(v.getPropertyPath().toString()).isEqualTo("body");
			assertThat(v.getMessage()).isEqualTo("O corpo do email é obrigatório");
		});
	}

	@Test
	void shouldFailWhenSubjectIsTooShort() {
		EmailRequestDto dto = new EmailRequestDto("sender@example.com", "recipient@example.com", "ab",
				"Corpo do e-mail com mais de 10 caracteres.");

		Set<ConstraintViolation<EmailRequestDto>> violations = validate(dto);
		assertThat(violations).anySatisfy(v -> {
			assertThat(v.getPropertyPath().toString()).isEqualTo("subject");
			assertThat(v.getMessage()).isEqualTo("O assunto deve ter entre 3 e 200 caracteres");
		});
	}

	@Test
	void shouldFailWhenSubjectIsTooLong() {
		String longSubject = "a".repeat(201);
		EmailRequestDto dto = new EmailRequestDto("sender@example.com", "recipient@example.com", longSubject,
				"Corpo do e-mail com mais de 10 caracteres.");

		Set<ConstraintViolation<EmailRequestDto>> violations = validate(dto);
		assertThat(violations).anySatisfy(v -> {
			assertThat(v.getPropertyPath().toString()).isEqualTo("subject");
			assertThat(v.getMessage()).isEqualTo("O assunto deve ter entre 3 e 200 caracteres");
		});
	}

	@Test
	void shouldFailWhenBodyIsTooShort() {
		EmailRequestDto dto = new EmailRequestDto("sender@example.com", "recipient@example.com", "Assunto válido",
				"123456789");

		Set<ConstraintViolation<EmailRequestDto>> violations = validate(dto);
		assertThat(violations).anySatisfy(v -> {
			assertThat(v.getPropertyPath().toString()).isEqualTo("body");
			assertThat(v.getMessage()).isEqualTo("O corpo do email deve ter entre 10 e 5000 caracteres");
		});
	}

	@Test
	void shouldFailWhenBodyIsTooLong() {
		String longBody = "a".repeat(5001);
		EmailRequestDto dto = new EmailRequestDto("sender@example.com", "recipient@example.com", "Assunto válido",
				longBody);

		Set<ConstraintViolation<EmailRequestDto>> violations = validate(dto);
		assertThat(violations).anySatisfy(v -> {
			assertThat(v.getPropertyPath().toString()).isEqualTo("body");
			assertThat(v.getMessage()).isEqualTo("O corpo do email deve ter entre 10 e 5000 caracteres");
		});
	}

}