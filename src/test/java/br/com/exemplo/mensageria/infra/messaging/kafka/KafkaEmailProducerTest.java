package br.com.exemplo.mensageria.infra.messaging.kafka;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

import java.util.concurrent.CompletableFuture;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.test.util.ReflectionTestUtils;

import br.com.exemplo.mensageria.domain.exception.KafkaSendException;
import br.com.exemplo.mensageria.domain.model.ProcessedEmail;

class KafkaEmailProducerTest {

	private KafkaTemplate<String, ProcessedEmail> kafkaTemplate;
	private KafkaEmailProducer producer;

	@BeforeEach
	@SuppressWarnings("unchecked")
	void setup() {
		kafkaTemplate = mock(KafkaTemplate.class);
		producer = new KafkaEmailProducer(kafkaTemplate);

		ReflectionTestUtils.setField(producer, "topicName", "topic-test");
	}

	@Test
	void shouldSendMessageWithTopicAndKeyAndAwaitResult() throws Exception {
		ProcessedEmail email = mock(ProcessedEmail.class);
		when(email.getSender()).thenReturn("sender@example.com");
		when(email.getId()).thenReturn("id-123");
		when(email.getRecipient()).thenReturn("to@example.com");

		CompletableFuture<SendResult<String, ProcessedEmail>> future = CompletableFuture.completedFuture(null);

		when(kafkaTemplate.send(eq("topic-test"), eq("sender@example.com"), eq(email))).thenReturn(future);

		producer.publish(email);

		verify(kafkaTemplate, times(1)).send(eq("topic-test"), eq("sender@example.com"), eq(email));

		ArgumentCaptor<ProcessedEmail> valueCaptor = ArgumentCaptor.forClass(ProcessedEmail.class);
		verify(kafkaTemplate).send(eq("topic-test"), eq("sender@example.com"), valueCaptor.capture());
		assert valueCaptor.getValue() == email;
	}

	@Test
	void shouldThrowKafkaSendExceptionWhenFutureGetFails() throws Exception {
		ProcessedEmail email = mock(ProcessedEmail.class);
		when(email.getSender()).thenReturn("sender@example.com");

		CompletableFuture<SendResult<String, ProcessedEmail>> failedFuture = new CompletableFuture<>();
		failedFuture.completeExceptionally(new RuntimeException("boom"));

		when(kafkaTemplate.send(eq("topic-test"), eq("sender@example.com"), eq(email))).thenReturn(failedFuture);

		assertThatThrownBy(() -> producer.publish(email)).isInstanceOf(KafkaSendException.class)
				.hasMessage("Falha ao publicar mensagem no Kafka");

		verify(kafkaTemplate).send(eq("topic-test"), eq("sender@example.com"), eq(email));
	}

	@Test
	void shouldThrowKafkaSendExceptionWhenSendThrowsImmediately() {
		ProcessedEmail email = mock(ProcessedEmail.class);
		when(email.getSender()).thenReturn("sender@example.com");

		when(kafkaTemplate.send(eq("topic-test"), eq("sender@example.com"), eq(email)))
				.thenThrow(new RuntimeException("send failed"));

		assertThatThrownBy(() -> producer.publish(email)).isInstanceOf(KafkaSendException.class)
				.hasMessage("Falha ao publicar mensagem no Kafka");

		verify(kafkaTemplate).send(eq("topic-test"), eq("sender@example.com"), eq(email));
		verifyNoMoreInteractions(kafkaTemplate);
	}

}