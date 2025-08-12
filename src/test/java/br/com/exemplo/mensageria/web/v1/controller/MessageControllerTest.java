package br.com.exemplo.mensageria.web.v1.controller;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

import java.time.Instant;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import br.com.exemplo.mensageria.domain.model.ProcessedEmail;
import br.com.exemplo.mensageria.domain.service.EmailService;
import br.com.exemplo.mensageria.shared.mapper.EmailMapper;
import br.com.exemplo.mensageria.web.v1.controller.dto.request.EmailRequestDto;
import br.com.exemplo.mensageria.web.v1.controller.dto.response.EmailSendResponse;
import br.com.exemplo.mensageria.web.v1.controller.dto.response.HealthResponse;

@ExtendWith(MockitoExtension.class)
class MessageControllerTest {

	@Mock
	private EmailService emailService;

	@Mock
	private EmailMapper emailMapper;

	@InjectMocks
	private MessageController controller;

	private EmailRequestDto requestDto;

	@BeforeEach
	void setUp() {
		requestDto = mock(EmailRequestDto.class);
	}

	@Test
	void shouldPublishEmailMessageAndReturnOkResponse() {
		final ProcessedEmail processedEmail = new ProcessedEmail();
		when(emailMapper.toProcessedEmail(requestDto)).thenReturn(processedEmail);

		ResponseEntity<EmailSendResponse> response = controller.sendEmail(requestDto);

		assertThat(response).isNotNull();
		assertThat(response.getStatusCode().is2xxSuccessful()).isTrue();

		EmailSendResponse body = response.getBody();
		assertThat(body).isNotNull();
		assertThat(body.message()).isEqualTo("Mensagem email enviada com sucesso para processamento!");
		assertThat(body.email()).isSameAs(requestDto);
		assertThat(body.timestamp()).isNotNull();
		assertThat(body.timestamp()).isBeforeOrEqualTo(Instant.now());

		verify(emailMapper, times(1)).toProcessedEmail(requestDto);
		verify(emailService, times(1)).publish(processedEmail);
		verifyNoMoreInteractions(emailMapper, emailService);
	}

	@Test
	void shouldThrowExceptionWhenPublishFails() {
		final ProcessedEmail processedEmail = new ProcessedEmail();
		when(emailMapper.toProcessedEmail(any())).thenReturn(processedEmail);
		doThrow(new RuntimeException("publish failed")).when(emailService).publish(any());

		assertThrows(RuntimeException.class, () -> controller.sendEmail(requestDto));

		verify(emailMapper).toProcessedEmail(requestDto);
		verify(emailService).publish(any());
	}

	@Test
	void shouldReturnHealthStatusUpAndServiceName() {
		ResponseEntity<HealthResponse> response = controller.health();

		assertThat(response).isNotNull();
		assertThat(response.getStatusCode().is2xxSuccessful()).isTrue();

		HealthResponse body = response.getBody();
		assertThat(body).isNotNull();
		assertThat(body.status()).isEqualTo("UP");
		assertThat(body.service()).isEqualTo("Message Service");
		assertThat(body.timestamp()).isNotNull();
		assertThat(body.timestamp()).isAfterOrEqualTo(Instant.now());
		assertThat(body.timestamp()).isBeforeOrEqualTo(Instant.now());
	}

}