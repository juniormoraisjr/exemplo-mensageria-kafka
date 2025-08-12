package br.com.exemplo.mensageria.infra.messaging.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import br.com.exemplo.mensageria.domain.model.ProcessedEmail;
import br.com.exemplo.mensageria.domain.port.EmailConsumerPort;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class KafkaEmailConsumer {

	private final EmailConsumerPort consumerPort;

	public KafkaEmailConsumer(EmailConsumerPort consumerPort) {
		this.consumerPort = consumerPort;
	}

	@KafkaListener(topics = "${kafka.topic.name}", groupId = "${spring.kafka.consumer.group-id}")
	public void onMessage(ProcessedEmail email) {
		log.info("📥 [RECEBIDO]: id={}, to={}", email.getId(), email.getRecipient());

		consumerPort.process(email);
	}

}