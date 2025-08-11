package br.com.exemplo.mensageria.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import br.com.exemplo.mensageria.model.ProcessedEmail;

@Service
public class ConsumerService {

	@KafkaListener(topics = "${kafka.topic.name}", groupId = "email-group")
	public void processEmail(ProcessedEmail processedEmail) {
		try {
			// Simula processamento do email
			System.out.println("📧 Processando email:");
			System.out.println("   ID: " + processedEmail.getId());
			System.out.println("   De: " + processedEmail.getSender());
			System.out.println("   Para: " + processedEmail.getRecipient());
			System.out.println("   Assunto: " + processedEmail.getSubject());
			System.out.println("   Corpo: " + processedEmail.getBody());
			System.out.println("   Data de Processamento: " + processedEmail.getProcessingDate());
			System.out.println("   Status: " + processedEmail.getStatus());
			System.out.println("   Message ID: " + processedEmail.getMessageId());

			// Simula processamento específico
			Thread.sleep(1000); // Simula tempo de processamento

			// Atualiza status após processamento
			processedEmail.setStatus("PROCESSED");
			System.out.println("✅ Email processado com sucesso! Status: " + processedEmail.getStatus());

		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			System.err.println("❌ Erro durante o processamento: " + e.getMessage());
		} catch (Exception e) {
			System.err.println("❌ Erro inesperado: " + e.getMessage());
		}
	}
}