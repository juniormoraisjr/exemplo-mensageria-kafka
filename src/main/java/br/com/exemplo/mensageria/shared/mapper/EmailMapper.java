package br.com.exemplo.mensageria.shared.mapper;

import org.springframework.stereotype.Component;

import br.com.exemplo.mensageria.domain.model.ProcessedEmail;
import br.com.exemplo.mensageria.web.v1.controller.dto.request.EmailRequestDto;

@Component
public class EmailMapper {

	public ProcessedEmail toProcessedEmail(EmailRequestDto dtoRequest) {
		return new ProcessedEmail(
			dtoRequest.getSender(), 
			dtoRequest.getRecipient(), 
			dtoRequest.getSubject(),
			dtoRequest.getBody()
		);
	}

}