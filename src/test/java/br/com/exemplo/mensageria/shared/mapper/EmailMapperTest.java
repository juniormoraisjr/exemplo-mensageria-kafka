package br.com.exemplo.mensageria.shared.mapper;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

import br.com.exemplo.mensageria.domain.model.ProcessedEmail;
import br.com.exemplo.mensageria.web.v1.controller.dto.request.EmailRequestDto;

class EmailMapperTest {

	private final EmailMapper mapper = new EmailMapper();

	@Test
	void shouldMapEmailRequestDtoToProcessedEmailCorrectly() {
		EmailRequestDto dto = new EmailRequestDto("sender@example.com", "recipient@example.com", "Assunto válido",
				"Corpo do e-mail com mais de 10 caracteres.");

		ProcessedEmail processed = mapper.toProcessedEmail(dto);

		assertThat(processed).isNotNull();
		assertThat(processed.getSender()).isEqualTo(dto.getSender());
		assertThat(processed.getRecipient()).isEqualTo(dto.getRecipient());
		assertThat(processed.getSubject()).isEqualTo(dto.getSubject());
		assertThat(processed.getBody()).isEqualTo(dto.getBody());
	}

	@Test
	void shouldHandleNullFieldsCorrectly() {
		EmailRequestDto dto = new EmailRequestDto(null, null, null, null);

		ProcessedEmail processed = mapper.toProcessedEmail(dto);

		assertThat(processed).isNotNull();
		assertThat(processed.getSender()).isNull();
		assertThat(processed.getRecipient()).isNull();
		assertThat(processed.getSubject()).isNull();
		assertThat(processed.getBody()).isNull();
	}

}