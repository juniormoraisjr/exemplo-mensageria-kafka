package br.com.exemplo.mensageria.web.v1.controller.dto.response;

import java.time.Instant;

public record HealthResponse(String status, String service, Instant timestamp) {

}