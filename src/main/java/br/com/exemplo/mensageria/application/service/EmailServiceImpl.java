package br.com.exemplo.mensageria.application.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import br.com.exemplo.mensageria.domain.model.ProcessedEmail;
import br.com.exemplo.mensageria.domain.port.EmailConsumerPort;
import br.com.exemplo.mensageria.domain.port.EmailProducerPort;
import br.com.exemplo.mensageria.domain.service.EmailService;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class EmailServiceImpl implements EmailService, EmailConsumerPort {

	private final EmailProducerPort producerPort;

	public EmailServiceImpl(EmailProducerPort producerPort) {
		this.producerPort = producerPort;
	}

	@Override
	public void publish(ProcessedEmail email) {
		producerPort.publish(email);

		log.info("📤 [EMAIL ENFILEIRADO] id={}, destinatário='{}', assunto='{}', status={}, mensagemId={}",
				email.getId(), email.getRecipient(), email.getSubject(), email.getStatus(), email.getMessageId());
	}

	@Override
	public void process(ProcessedEmail email) {
		log.info("📨 [INICIANDO PROCESSAMENTO] {}", email);

		try {
			email.setStatus("PROCESSED");
			log.info("✅ [PROCESSAMENTO CONCLUÍDO] id={}, status={}, processamentoFinalizado={}", email.getId(),
					email.getStatus(), LocalDateTime.now());
		} catch (Exception e) {
			log.error("❌ [ERRO NO PROCESSAMENTO] id={}, assunto='{}', destinatário='{}'", email.getId(),
					email.getSubject(), email.getRecipient(), e);
		}
	}

}