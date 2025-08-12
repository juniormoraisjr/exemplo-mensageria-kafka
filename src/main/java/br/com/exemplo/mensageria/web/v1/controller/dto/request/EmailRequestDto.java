package br.com.exemplo.mensageria.web.v1.controller.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Requisição para envio de e-mail")
public class EmailRequestDto {

	@NotBlank(message = "O remetente é obrigatório")
	private String sender;

	@NotBlank(message = "O destinatário é obrigatório")
	private String recipient;

	@NotBlank(message = "O assunto é obrigatório")
	@Size(min = 3, max = 200, message = "O assunto deve ter entre 3 e 200 caracteres")
	private String subject;

	@NotBlank(message = "O corpo do email é obrigatório")
	@Size(min = 10, max = 5000, message = "O corpo do email deve ter entre 10 e 5000 caracteres")
	private String body;

}