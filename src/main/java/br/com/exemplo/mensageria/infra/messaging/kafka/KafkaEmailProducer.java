package br.com.exemplo.mensageria.infra.messaging.kafka;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import br.com.exemplo.mensageria.domain.exception.KafkaSendException;
import br.com.exemplo.mensageria.domain.model.ProcessedEmail;
import br.com.exemplo.mensageria.domain.port.EmailProducerPort;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class KafkaEmailProducer implements EmailProducerPort {

	@Value("${kafka.topic.name}")
	private String topicName;

	private final KafkaTemplate<String, ProcessedEmail> kafkaTemplate;

	public KafkaEmailProducer(KafkaTemplate<String, ProcessedEmail> kafkaTemplate) {
		this.kafkaTemplate = kafkaTemplate;
	}

	@Override
	public void publish(ProcessedEmail email) {
		try {
			kafkaTemplate.send(topicName, email.getSender(), email).get();

			log.info("📤 [ENFILEIRADO]: topic={}, key={}, id={}, to={}", topicName, email.getSender(), email.getId(),
					email.getRecipient());
		} catch (Exception ex) {
			throw new KafkaSendException("Falha ao publicar mensagem no Kafka");
		}
	}

}