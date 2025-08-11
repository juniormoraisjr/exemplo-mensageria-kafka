# Sistema de Mensageria com Apache Kafka

Sistema de mensageria assíncrona que simula produção e consumo de emails utilizando Apache Kafka, Spring Boot e Spring Kafka. O sistema implementa validações robustas, conversão de DTOs e processamento assíncrono de mensagens.

## 🚀 Funcionalidades

- **Produção de Emails**: API REST para envio de emails com validação completa
- **Consumo Assíncrono**: Processamento automático de emails via Kafka
- **Validações**: Campos obrigatórios, formato de email e tamanhos específicos
- **Conversão de DTOs**: Transformação automática de Request DTO para modelo interno
- **Monitoramento**: Interface web para acompanhar mensagens em tempo real
- **Tratamento de Erros**: Respostas padronizadas e logs detalhados
- **Health Check**: Endpoint para verificar status do serviço

## 🛠️ Tecnologias Utilizadas

- **Java 17+**
- **Spring Boot 3.x**
- **Spring Kafka**
- **Apache Kafka**
- **Maven**
- **Docker & Docker Compose**
- **Lombok**
- **Bean Validation (Jakarta)**

## 🏗️ Arquitetura

### Modelos de Dados

- **`Email`**: Request DTO com validações para entrada de dados
- **`ProcessedEmail`**: Modelo interno com metadados de processamento
- **`EmailConverter`**: Conversor entre DTO e modelo interno

### Serviços

- **`ProducerService`**: Envia emails para o tópico Kafka
- **`ConsumerService`**: Processa emails recebidos do Kafka
- **`MessageController`**: API REST para envio de mensagens

### Fluxo de Processamento

```
Cliente → Email DTO → Validação → Conversão → ProcessedEmail → Kafka → Consumer → Processamento
```

## 📋 Pré-requisitos

- Java 17 ou superior
- Docker e Docker Compose
- Maven 3.6+

## 🚀 Como Executar

### 1. Subir o ambiente Kafka
```bash
docker-compose up -d
```

### 2. Executar a aplicação
```bash
mvn spring-boot:run
```

### 3. Verificar se está funcionando
```bash
curl http://localhost:8082/api/v1/messages/health
```

## 📡 Endpoints da API

### Envio de Email
```bash
POST /api/v1/messages/email
Content-Type: application/json

{
  "sender": "usuario@exemplo.com",
  "recipient": "destino@exemplo.com",
  "subject": "Teste de Email",
  "body": "Este é um email de teste via Kafka"
}
```

### Envio de Mensagem Simples
```bash
POST /api/v1/messages/simple
Content-Type: application/json

{
  "message": "Mensagem de teste"
}
```

### Health Check
```bash
GET /api/v1/messages/health
```

## 🔍 Monitoramento

### Kafka UI
- **URL**: http://localhost:8080
- **Tópico**: `emails`
- **Grupo**: `email-group`

### Logs da Aplicação
- **Porta**: 8082
- **Logs**: Console da aplicação com emojis para facilitar identificação

## 📁 Estrutura do Projeto

```
src/main/java/br/com/exemplo/mensageria/kafka/
├── MensageriaKafkaApplication.java      # Classe principal da aplicação
├── controller/
│   └── v1/
│       └── MessageController.java       # Controlador REST da API
├── model/
│   ├── Email.java                       # Request DTO com validações
│   └── ProcessedEmail.java             # Modelo interno para processamento
├── converter/
│   └── EmailConverter.java             # Conversor DTO ↔ Modelo interno
└── service/
    ├── ProducerService.java             # Serviço produtor de mensagens
    └── ConsumerService.java             # Serviço consumidor com processamento
```

## ⚙️ Configurações

### application.properties
- **Porta**: 8082
- **Tópico Kafka**: `emails`
- **Grupo Consumer**: `email-group`
- **Serialização**: JSON para ProcessedEmail

### Docker Compose
- **Kafka**: Porta 9092
- **Kafka UI**: Porta 8080
- **Zookeeper**: Porta 2181

## 🔒 Validações Implementadas

### Campos Obrigatórios
- **sender**: Email válido do remetente
- **recipient**: Email válido do destinatário
- **subject**: Assunto (3-200 caracteres)
- **body**: Corpo do email (10-5000 caracteres)

### Anotações de Validação
- `@NotBlank`: Campos obrigatórios
- `@Email`: Formato de email válido
- `@Size`: Limites de tamanho para assunto e corpo

## 📊 Exemplos de Uso

### Exemplo 1: Email Válido
```bash
curl -X POST http://localhost:8082/api/v1/messages/email \
  -H "Content-Type: application/json" \
  -d '{
    "sender": "joao@empresa.com",
    "recipient": "maria@empresa.com",
    "subject": "Reunião de Projeto",
    "body": "Olá Maria, gostaria de agendar nossa reunião de projeto para amanhã às 14h."
  }'
```

### Exemplo 2: Email Inválido (Campo Faltando)
```bash
curl -X POST http://localhost:8082/api/v1/messages/email \
  -H "Content-Type: application/json" \
  -d '{
    "sender": "joao@empresa.com",
    "recipient": "maria@empresa.com",
    "subject": "Reunião"
  }'
```

## 🚨 Tratamento de Erros

### Códigos de Status HTTP
- **200**: Sucesso
- **400**: Erro de validação
- **500**: Erro interno do servidor

### Respostas de Erro
```json
{
  "error": "Descrição do erro",
  "message": "Detalhes técnicos",
  "timestamp": 1703123456789
}
```

## 🔧 Troubleshooting

### Problemas Comuns
1. **Kafka não conecta**: Verificar se Docker está rodando
2. **Validação falha**: Verificar campos obrigatórios e formatos
3. **Serialização**: Verificar configurações do Kafka

### Comandos Úteis
```bash
# Ver logs do Kafka
docker logs kafka

# Ver tópicos
docker exec -it kafka kafka-topics.sh --list --bootstrap-server localhost:9092

# Ver mensagens
docker exec -it kafka kafka-console-consumer.sh --bootstrap-server localhost:9092 --topic emails --from-beginning
```

## 📝 Conceitos Importantes

### DTO (Data Transfer Object)
- **Email**: DTO de entrada com validações
- **ProcessedEmail**: Modelo interno com metadados

### Conversor
- **EmailConverter**: Transforma DTO em modelo interno
- **Separação de Responsabilidades**: API vs. Processamento

### Validações
- **Bean Validation**: Validações automáticas
- **Mensagens Personalizadas**: Erros em português
- **Validação em Tempo Real**: Antes do processamento

## 🚀 Vantagens da Arquitetura

1. **Separação de Responsabilidades**: DTO vs. Modelo interno
2. **Validações Robustas**: Campos obrigatórios e formatos
3. **Processamento Assíncrono**: Kafka para escalabilidade
4. **Monitoramento**: Interface web para acompanhamento
5. **Tratamento de Erros**: Respostas padronizadas
6. **Conversão Automática**: DTO para modelo interno

## 📚 Documentação Adicional

- **Exemplos Práticos**: `exemplos-email.md`
- **Configurações Docker**: `docker-compose.yml`
- **Dependências**: `pom.xml`