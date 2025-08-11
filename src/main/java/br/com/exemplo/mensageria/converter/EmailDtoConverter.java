package br.com.exemplo.mensageria.converter;

import org.springframework.stereotype.Component;

import br.com.exemplo.mensageria.controller.dto.EmailRequestDto;
import br.com.exemplo.mensageria.model.ProcessedEmail;

@Component
public class EmailDtoConverter {

	public ProcessedEmail toProcessedEmail(EmailRequestDto dtoRequest) {
		return new ProcessedEmail(
			dtoRequest.getSender(), 
			dtoRequest.getRecipient(), 
			dtoRequest.getSubject(),
			dtoRequest.getBody()
		);
	}

}