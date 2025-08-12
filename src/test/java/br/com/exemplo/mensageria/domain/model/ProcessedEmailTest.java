package br.com.exemplo.mensageria.domain.model;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class ProcessedEmailTest {

	@Test
	void shouldStoreValuesCorrectly() {
		String sender = "sender@example.com";
		String recipient = "recipient@example.com";
		String subject = "Assunto válido";
		String body = "Corpo do e-mail com mais de 10 caracteres.";

		ProcessedEmail email = new ProcessedEmail(sender, recipient, subject, body);

		assertThat(email.getSender()).isEqualTo(sender);
		assertThat(email.getRecipient()).isEqualTo(recipient);
		assertThat(email.getSubject()).isEqualTo(subject);
		assertThat(email.getBody()).isEqualTo(body);
	}

	@Test
	void shouldBeNotEqualWhenAllFieldsMatch() {
		ProcessedEmail e1 = new ProcessedEmail("a", "b", "c", "d");
		ProcessedEmail e2 = new ProcessedEmail("a", "b", "c", "d");

		assertThat(e1).isNotEqualTo(e2);
	}

	@Test
	void shouldNotBeEqualWhenAnyFieldDiffers() {
		ProcessedEmail base = new ProcessedEmail("a", "b", "c", "d");

		assertThat(base).isNotEqualTo(new ProcessedEmail("x", "b", "c", "d"));
		assertThat(base).isNotEqualTo(new ProcessedEmail("a", "y", "c", "d"));
		assertThat(base).isNotEqualTo(new ProcessedEmail("a", "b", "z", "d"));
		assertThat(base).isNotEqualTo(new ProcessedEmail("a", "b", "c", "w"));
	}

	@Test
	void shouldContainFieldsInToString() {
		ProcessedEmail email = new ProcessedEmail("sender@example.com", "recipient@example.com", "subject", "body");

		String s = email.toString();
		assertThat(s).contains("sender@example.com");
		assertThat(s).contains("recipient@example.com");
		assertThat(s).contains("subject");
		assertThat(s).contains("id");
	}

}