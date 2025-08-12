package br.com.exemplo.mensageria.application.service;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import br.com.exemplo.mensageria.domain.exception.KafkaSendException;
import br.com.exemplo.mensageria.domain.model.ProcessedEmail;
import br.com.exemplo.mensageria.domain.port.EmailProducerPort;

@ExtendWith(MockitoExtension.class)
class EmailServiceImplTest {

	@Mock
	private EmailProducerPort producerPort;

	@InjectMocks
	private EmailServiceImpl service;

	@Test
	void shouldDelegatePublishToProducerPort() {
		ProcessedEmail email = mock(ProcessedEmail.class);

		service.publish(email);

		verify(producerPort, times(1)).publish(email);
		verifyNoMoreInteractions(producerPort);
	}

	@Test
	void shouldPropagateExceptionWhenProducerPublishFails() {
		ProcessedEmail email = mock(ProcessedEmail.class);
		doThrow(new KafkaSendException("Falha ao publicar")).when(producerPort).publish(email);

		assertThatThrownBy(() -> service.publish(email)).isInstanceOf(KafkaSendException.class)
				.hasMessageContaining("Falha ao publicar");

		verify(producerPort).publish(email);
	}

	@Test
	void processShouldSetStatusProcessedAndNotThrow() {
		ProcessedEmail email = mock(ProcessedEmail.class);

		assertThatCode(() -> service.process(email)).doesNotThrowAnyException();

		verify(email).setStatus("PROCESSED");
	}

	@Test
	void processShouldCatchExceptionsFromEmailSetStatus() {
		ProcessedEmail email = mock(ProcessedEmail.class);
		when(email.getId()).thenReturn("id-err");
		when(email.getSubject()).thenReturn("subject");
		when(email.getRecipient()).thenReturn("to@example.com");

		doThrow(new RuntimeException("boom")).when(email).setStatus(anyString());

		assertThatCode(() -> service.process(email)).doesNotThrowAnyException();

		verify(email).setStatus("PROCESSED");
	}

}