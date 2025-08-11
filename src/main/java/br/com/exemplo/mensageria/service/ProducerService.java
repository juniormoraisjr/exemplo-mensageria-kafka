package br.com.exemplo.mensageria.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import br.com.exemplo.mensageria.controller.dto.EmailRequestDto;
import br.com.exemplo.mensageria.converter.EmailDtoConverter;
import br.com.exemplo.mensageria.model.ProcessedEmail;

@Service
public class ProducerService {

	@Autowired
	private KafkaTemplate<String, ProcessedEmail> kafkaTemplate;

	@Autowired
	private EmailDtoConverter emailConverter;

	@Value("${kafka.topic.name}")
	private String topicName;

	public void sendEmail(EmailRequestDto dto) {
		ProcessedEmail processedEmail = emailConverter.toProcessedEmail(dto);
		kafkaTemplate.send(topicName, processedEmail.getSender(), processedEmail);

		System.out.println("📧 Email enviado para o tópico '" + topicName + "': " + processedEmail);
	}

}
