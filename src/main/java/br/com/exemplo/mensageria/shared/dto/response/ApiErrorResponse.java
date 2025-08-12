package br.com.exemplo.mensageria.shared.dto.response;

import java.time.Instant;

public record ApiErrorResponse(String error, String message, Instant timestamp) {

}