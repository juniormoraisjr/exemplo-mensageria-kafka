package br.com.exemplo.mensageria.web.v1.controller;

import java.time.Instant;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.exemplo.mensageria.domain.service.EmailService;
import br.com.exemplo.mensageria.shared.mapper.EmailMapper;
import br.com.exemplo.mensageria.web.v1.controller.dto.request.EmailRequestDto;
import br.com.exemplo.mensageria.web.v1.controller.dto.response.EmailSendResponse;
import br.com.exemplo.mensageria.web.v1.controller.dto.response.HealthResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/messages")
@Tag(name = "Mensageria", description = "API para envio e processamento de mensagens de email")
public class MessageController {

    private final EmailService emailService;
    
    private final EmailMapper mapper;

    public MessageController(EmailService emailService, EmailMapper mapper) {
        this.emailService = emailService;
        this.mapper = mapper;
    }

    @PostMapping("/email")
    @Operation(
        summary = "Enviar Email",
        description = "Envia um email para processamento assíncrono via Kafka"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200", 
            description = "Email enviado com sucesso",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = EmailSendResponse.class)
            )
        ),
        @ApiResponse(
            responseCode = "400", 
            description = "Dados inválidos ou campos obrigatórios não preenchidos"
        ),
        @ApiResponse(
            responseCode = "503", 
            description = "Serviço Kafka indisponível"
        )
    })
	public ResponseEntity<EmailSendResponse> sendEmail(@Valid @RequestBody EmailRequestDto dto) {
		emailService.publish(mapper.toProcessedEmail(dto));

        return ResponseEntity.ok(new EmailSendResponse(
            "Mensagem email enviada com sucesso para processamento!",
            dto,
            Instant.now()
        ));
    }

    @GetMapping("/health")
    @Operation(
        summary = "Health Check",
        description = "Verifica o status de saúde do serviço"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200", 
            description = "Serviço funcionando normalmente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = HealthResponse.class)
            )
        )
    })
    public ResponseEntity<HealthResponse> health() {   	
        return ResponseEntity.ok(new HealthResponse(
            "UP",
            "Message Service",
            Instant.now()
        ));
    }

}