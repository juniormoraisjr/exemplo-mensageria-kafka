package br.com.exemplo.mensageria.domain.port;

import br.com.exemplo.mensageria.domain.model.ProcessedEmail;

public interface EmailProducerPort {

	void publish(ProcessedEmail email);

}