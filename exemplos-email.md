# Exemplos de Uso da API de Mensageria com Kafka

Este documento contém exemplos práticos de como usar a API de mensageria que utiliza Apache Kafka para processamento assíncrono de emails.

## 🚀 Endpoints Disponíveis

### 1. Envio de Email com Validação
**POST** `/api/v1/messages/email`

Envia um email com validação completa de todos os campos obrigatórios.

#### Exemplo de Requisição Válida:
```bash
curl -X POST http://localhost:8082/api/v1/messages/email \
  -H "Content-Type: application/json" \
  -d '{
    "sender": "joao.silva@empresa.com",
    "recipient": "maria.santos@empresa.com",
    "subject": "Reunião de Projeto - Amanhã",
    "body": "Olá Maria, gostaria de confirmar nossa reunião de amanhã às 14h para discutir o projeto de mensageria. Por favor, confirme sua disponibilidade."
  }'
```

#### Resposta de Sucesso:
```json
{
  "message": "Email enviado com sucesso para processamento",
  "email": {
    "sender": "joao.silva@empresa.com",
    "recipient": "maria.santos@empresa.com",
    "subject": "Reunião de Projeto - Amanhã",
    "body": "Olá Maria, gostaria de confirmar nossa reunião de amanhã às 14h para discutir o projeto de mensageria. Por favor, confirme sua disponibilidade."
  },
  "timestamp": 1703123456789
}
```

#### Exemplo de Requisição Inválida (Campo Faltando):
```bash
curl -X POST http://localhost:8082/api/v1/messages/email \
  -H "Content-Type: application/json" \
  -d '{
    "sender": "joao.silva@empresa.com",
    "recipient": "maria.santos@empresa.com",
    "subject": "Reunião de Projeto"
  }'
```

#### Resposta de Erro de Validação:
```json
{
  "timestamp": "2023-12-21T10:30:00.000+00:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Validation failed for argument [email] in public method org.springframework.http.ResponseEntity<java.util.Map<java.lang.String,java.lang.Object>> br.com.exemplo.mensageria.kafka.controller.v1.MessageController.sendEmail(br.com.exemplo.mensageria.kafka.model.Email): [Field error in object 'email' on field 'body': rejected value [null]; codes [NotBlank.email.body,NotBlank.body,NotBlank.java.lang.String,NotBlank]; arguments [org.springframework.context.support.DefaultMessageSourceResolvable: codes [email.body,body]; arguments []; default message [body]]; default message [O corpo do email é obrigatório]]",
  "path": "/api/v1/messages/email"
}
```

### 2. Envio de Mensagem Simples
**POST** `/api/v1/messages/simple`

Envia uma mensagem simples que será convertida automaticamente em email.

#### Exemplo de Requisição:
```bash
curl -X POST http://localhost:8082/api/v1/messages/simple \
  -H "Content-Type: application/json" \
  -d '{
    "message": "Esta é uma mensagem de teste do sistema"
  }'
```

#### Resposta de Sucesso:
```json
{
  "message": "Mensagem enviada com sucesso",
  "content": "Esta é uma mensagem de teste do sistema",
  "timestamp": 1703123456789
}
```

### 3. Health Check
**GET** `/api/v1/messages/health`

Verifica o status do serviço.

#### Exemplo de Requisição:
```bash
curl -X GET http://localhost:8082/api/v1/messages/health
```

#### Resposta:
```json
{
  "status": "UP",
  "service": "Message Service",
  "timestamp": 1703123456789
}
```

## 📧 Validações Implementadas

### Campos Obrigatórios:
- **sender**: Email válido do remetente
- **recipient**: Email válido do destinatário  
- **subject**: Assunto com 3-200 caracteres
- **body**: Corpo do email com 10-5000 caracteres

### Regras de Validação:
- Todos os campos são obrigatórios (`@NotBlank`)
- Emails devem ter formato válido (`@Email`)
- Assunto deve ter entre 3 e 200 caracteres
- Corpo deve ter entre 10 e 5000 caracteres

## 🔄 Fluxo de Processamento

1. **Request DTO**: O cliente envia um `Email` com validações
2. **Conversão**: O `EmailConverter` transforma o DTO em `ProcessedEmail`
3. **Produção**: O `ProducerService` envia o `ProcessedEmail` para o tópico Kafka
4. **Consumo**: O `ConsumerService` processa o `ProcessedEmail` recebido
5. **Processamento**: Sistema simula processamento e atualiza status

## 📊 Monitoramento

### Verificar Logs da Aplicação:
```bash
# Logs do producer
tail -f logs/spring.log | grep "📧 Email enviado"

# Logs do consumer
tail -f logs/spring.log | grep "📧 Processando email"
```

### Verificar Tópico Kafka:
```bash
# Listar tópicos
docker exec -it kafka kafka-topics.sh --list --bootstrap-server localhost:9092

# Ver mensagens no tópico
docker exec -it kafka kafka-console-consumer.sh --bootstrap-server localhost:9092 --topic emails --from-beginning
```

### Acessar Kafka UI:
- **URL**: http://localhost:8080
- **Tópico**: `emails`
- **Grupo**: `email-group`

## 🚨 Tratamento de Erros

### Erros de Validação (400):
- Campos obrigatórios faltando
- Formato de email inválido
- Tamanho de campos fora do limite

### Erros Internos (500):
- Problemas de conexão com Kafka
- Erros durante o processamento
- Falhas na serialização/deserialização

## 🔧 Troubleshooting

### Problema: Validação falhando
**Solução**: Verificar se todos os campos obrigatórios estão preenchidos e com formato correto.

### Problema: Email não sendo processado
**Solução**: 
1. Verificar se o Kafka está rodando
2. Verificar logs da aplicação
3. Verificar se o tópico existe
4. Verificar configurações de serialização

### Problema: Erro de serialização
**Solução**: Verificar se as classes estão no pacote correto e se as configurações do Kafka estão adequadas.

## 📝 Notas Importantes

- O modelo `Email` é usado apenas como Request DTO
- Internamente, o sistema trabalha com `ProcessedEmail`
- Todos os campos são validados antes do processamento
- O sistema gera IDs únicos e timestamps automaticamente
- O status é atualizado durante o processamento 