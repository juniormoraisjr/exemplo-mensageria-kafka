package br.com.exemplo.mensageria.controller.v1;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.exemplo.mensageria.controller.base.ApiFieldEnum;
import br.com.exemplo.mensageria.controller.dto.EmailRequestDto;
import br.com.exemplo.mensageria.service.ProducerService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/messages")
public class MessageController {

	@Autowired
	private ProducerService producerService;

	@PostMapping("/email")
	public ResponseEntity<Map<String, Object>> sendEmail(@Valid @RequestBody EmailRequestDto dto) {
		try {
			producerService.sendEmail(dto);

			return ResponseEntity.ok(Map.of(
			    ApiFieldEnum.MESSAGE.key(), "Mensagem email enviada com sucesso para processamento!",
			    ApiFieldEnum.EMAIL.key(), dto,
			    ApiFieldEnum.TIMESTAMP.key(), System.currentTimeMillis()
			));
		} catch (Exception e) {
			return ResponseEntity.internalServerError().body(Map.of(
				ApiFieldEnum.ERROR.key(), "Erro ao enviar email",
			    ApiFieldEnum.MESSAGE.key(), e.getMessage(),
			    ApiFieldEnum.TIMESTAMP.key(), System.currentTimeMillis()
			));
		}
	}

	@GetMapping("/health")
	public ResponseEntity<Map<String, Object>> health() {
		return ResponseEntity.ok(Map.of(
			ApiFieldEnum.STATUS.key(), "UP", 
			ApiFieldEnum.SERVICE.key(), "Message Service", 
			ApiFieldEnum.TIMESTAMP.key(), System.currentTimeMillis())
		);
	}

}