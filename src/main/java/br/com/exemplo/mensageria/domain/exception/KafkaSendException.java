package br.com.exemplo.mensageria.domain.exception;

public class KafkaSendException extends RuntimeException {

	private static final long serialVersionUID = 1888368250633691372L;

	public KafkaSendException(String message, Throwable cause) {
		super(message, cause);
	}

	public KafkaSendException(String message) {
		super(message);
	}

}