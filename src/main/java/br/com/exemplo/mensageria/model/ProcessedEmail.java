package br.com.exemplo.mensageria.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProcessedEmail {

    private String id;
    private String sender;
    private String recipient;
    private String subject;
    private String body;
    private LocalDateTime processingDate;
    private String status;
    private String messageId;

    public ProcessedEmail(String sender, String recipient, String subject, String body) {
        this.id = UUID.randomUUID().toString();
        this.sender = sender;
        this.recipient = recipient;
        this.subject = subject;
        this.body = body;
        this.processingDate = LocalDateTime.now();
        this.status = "PROCESSING";
        this.messageId = UUID.randomUUID().toString();
    }
}
