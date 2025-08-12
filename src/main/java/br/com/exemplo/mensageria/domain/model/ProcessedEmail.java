package br.com.exemplo.mensageria.domain.model;

import java.time.LocalDateTime;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProcessedEmail {

	private String id;

	private String sender;

	private String recipient;

	private String subject;

	private String body;

	private LocalDateTime processingDate;

	private String status;

	private String messageId;

	public ProcessedEmail(String sender, String recipient, String subject, String body) {
		this.id = UUID.randomUUID().toString();
		this.sender = sender;
		this.recipient = recipient;
		this.subject = subject;
		this.body = body;
		this.processingDate = LocalDateTime.now();
		this.status = "PROCESSING";
		this.messageId = UUID.randomUUID().toString();
	}

	@Override
	public String toString() {
		return "ProcessedEmail{id='%s', sender='%s', recipient='%s', subject='%s'}".formatted(id, sender, recipient,
				subject);
	}

}