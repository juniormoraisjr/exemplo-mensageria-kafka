package br.com.exemplo.mensageria.infra.messaging.kafka;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

import java.lang.reflect.Method;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.kafka.annotation.KafkaListener;

import br.com.exemplo.mensageria.domain.model.ProcessedEmail;
import br.com.exemplo.mensageria.domain.port.EmailConsumerPort;

@ExtendWith(MockitoExtension.class)
class KafkaEmailConsumerTest {

	@Mock
	private EmailConsumerPort consumerPort;

	@InjectMocks
	private KafkaEmailConsumer kafkaEmailConsumer;

	@Test
	void shouldDelegateEmailToConsumerPort() {
		ProcessedEmail email = mock(ProcessedEmail.class);
		when(email.getId()).thenReturn("123");
		when(email.getRecipient()).thenReturn("to@example.com");

		kafkaEmailConsumer.onMessage(email);

		verify(consumerPort, times(1)).process(email);
		verifyNoMoreInteractions(consumerPort);
	}

	@Test
	void shouldPropagateExceptionWhenConsumerPortFails() {
		ProcessedEmail email = mock(ProcessedEmail.class);
		when(email.getId()).thenReturn("123");
		when(email.getRecipient()).thenReturn("to@example.com");
		doThrow(new RuntimeException("processing failed")).when(consumerPort).process(any());

		assertThrows(RuntimeException.class, () -> kafkaEmailConsumer.onMessage(email));
		verify(consumerPort).process(email);
	}

	@Test
	void shouldHaveKafkaListenerAnnotationWithExpectedPlaceholders() throws Exception {
		Method method = KafkaEmailConsumer.class.getMethod("onMessage", ProcessedEmail.class);
		KafkaListener ann = method.getAnnotation(KafkaListener.class);

		org.assertj.core.api.Assertions.assertThat(ann).isNotNull();

		org.assertj.core.api.Assertions.assertThat(ann.topics()).containsExactly("${kafka.topic.name}");
		org.assertj.core.api.Assertions.assertThat(ann.groupId()).isEqualTo("${spring.kafka.consumer.group-id}");
	}

}