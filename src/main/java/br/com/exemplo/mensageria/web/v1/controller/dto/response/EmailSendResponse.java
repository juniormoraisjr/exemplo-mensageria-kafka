package br.com.exemplo.mensageria.web.v1.controller.dto.response;

import java.time.Instant;

public record EmailSendResponse(String message, Object email, Instant timestamp) {

}