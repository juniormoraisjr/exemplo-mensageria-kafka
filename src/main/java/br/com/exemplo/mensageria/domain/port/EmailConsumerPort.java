package br.com.exemplo.mensageria.domain.port;

import br.com.exemplo.mensageria.domain.model.ProcessedEmail;

public interface EmailConsumerPort {

	void process(ProcessedEmail email);

}