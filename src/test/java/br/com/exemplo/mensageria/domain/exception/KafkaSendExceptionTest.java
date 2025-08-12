package br.com.exemplo.mensageria.domain.exception;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class KafkaSendExceptionTest {

	@Test
	void shouldStoreMessageAndCauseWhenUsingMessageAndCauseConstructor() {
		String message = "Falha ao enviar para Kafka";
		Throwable cause = new RuntimeException("Erro de conexão");

		KafkaSendException ex = new KafkaSendException(message, cause);

		assertThat(ex).isInstanceOf(RuntimeException.class);
		assertThat(ex.getMessage()).isEqualTo(message);
		assertThat(ex.getCause()).isSameAs(cause);
	}

	@Test
	void shouldStoreOnlyMessageWhenUsingMessageConstructor() {
		String message = "Falha ao enviar para Kafka";

		KafkaSendException ex = new KafkaSendException(message);

		assertThat(ex).isInstanceOf(RuntimeException.class);
		assertThat(ex.getMessage()).isEqualTo(message);
		assertThat(ex.getCause()).isNull();
	}

}