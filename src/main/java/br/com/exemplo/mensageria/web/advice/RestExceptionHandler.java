package br.com.exemplo.mensageria.web.advice;

import java.time.Instant;
import java.util.stream.Collectors;

import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.messaging.handler.annotation.support.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import br.com.exemplo.mensageria.domain.exception.KafkaSendException;
import br.com.exemplo.mensageria.shared.dto.response.ApiErrorResponse;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Order(Ordered.HIGHEST_PRECEDENCE)
@RestControllerAdvice
public class RestExceptionHandler {

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ApiErrorResponse> handleValidation(MethodArgumentNotValidException ex) {
		String msg = ex.getBindingResult().getFieldErrors().stream()
				.map(err -> err.getField() + ": " + err.getDefaultMessage()).collect(Collectors.joining("; "));

		if (msg.isBlank())
			msg = "Parâmetros inválidos";

		log.debug("Erro de validação: {}", msg);
		return ResponseEntity.badRequest().body(new ApiErrorResponse("error", msg, Instant.now()));
	}

	@ExceptionHandler(ConstraintViolationException.class)
	public ResponseEntity<ApiErrorResponse> handleConstraint(ConstraintViolationException ex) {
		String msg = ex.getConstraintViolations().stream().map(v -> v.getPropertyPath() + ": " + v.getMessage())
				.collect(Collectors.joining("; "));

		log.debug("Violação de constraint: {}", msg);
		return ResponseEntity.badRequest().body(new ApiErrorResponse("error", msg, Instant.now()));
	}

	@ExceptionHandler(HttpMessageNotReadableException.class)
	public ResponseEntity<ApiErrorResponse> handleNotReadable(HttpMessageNotReadableException ex) {
		log.debug("Payload inválido: {}", ex.getMessage());
		return ResponseEntity.badRequest()
				.body(new ApiErrorResponse("error", "Payload inválido ou malformado", Instant.now()));
	}

	@ExceptionHandler(KafkaSendException.class)
	public ResponseEntity<ApiErrorResponse> handleKafka(KafkaSendException ex) {
		log.error("Falha ao publicar no Kafka", ex);
		return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
				.body(new ApiErrorResponse("error", ex.getMessage(), Instant.now()));
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<ApiErrorResponse> handleGeneric(Exception ex) {
		log.error("Erro inesperado", ex);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
				.body(new ApiErrorResponse("error", "Erro interno no servidor", Instant.now()));
	}

}