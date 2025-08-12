package br.com.exemplo.mensageria.domain.service;

import br.com.exemplo.mensageria.domain.model.ProcessedEmail;

public interface EmailService {

	void publish(ProcessedEmail email);

	void process(ProcessedEmail email);

}