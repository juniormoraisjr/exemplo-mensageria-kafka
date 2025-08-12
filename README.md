# Sistema de Mensageria com Apache Kafka

Sistema de mensageria assíncrona que implementa produção e consumo de mensagens para emails utilizando Apache Kafka, Spring Boot e Spring Kafka. O sistema implementa validações, conversão de DTOs, processamento assíncrono de mensagens seguindo os princípios da arquitetura básica.

## 🚀 Funcionalidades

- **Produção de Emails**: API REST para envio de emails com validação automática
- **Consumo Assíncrono**: Processamento automático de emails via Kafka
- **Validações**: Campos obrigatórios, formato de email e tamanhos específicos
- **Conversão de DTOs**: Transformação automática de Request DTO para modelo de domínio
- **Monitoramento**: Interface web para acompanhar mensagens em tempo real
- **Health Check**: Endpoint para verificar status do serviço
- **Tratamento de Erros**: Respostas padronizadas e logs estruturados
- **Arquitetura **: Separação clara entre camadas de domínio, infraestrutura e apresentação
- **Documentação Automática**: Swagger/OpenAPI para documentação interativa da API

## 🛠️ Tecnologias Utilizadas

- **Java 17**
- **Spring Boot 3.5.4**
- **Spring Kafka 3.0.0**
- **Apache Kafka 3.7**
- **Maven 3.6+**
- **Docker & Docker Compose**
- **Lombok**
- **Bean Validation (Jakarta)**
- **Kafka UI** para monitoramento
- **Swagger/OpenAPI 3.0** para documentação da API

## 🏗️ Arquitetura

### Arquitetura

O projeto segue uma arquitetura limpa com separação clara de responsabilidades:

- **`web`**: Camada de apresentação com controladores REST e DTOs
- **`domain`**: Camada de domínio com modelos, serviços e regras de negócio
- **`application`**: Camada de aplicação com implementações de serviços
- **`infra`**: Camada de infraestrutura com implementações concretas
- **`shared`**: Código compartilhado entre camadas (mappers, DTOs de resposta)
- **`config`**: Configurações da aplicação (Swagger, etc.)

### Portas e Adaptadores

- **`EmailProducerPort`**: Interface para produção de mensagens (Porta)
- **`EmailConsumerPort`**: Interface para consumo de mensagens (Porta)
- **`KafkaEmailProducer`**: Implementação Kafka do produtor (Adaptador)
- **`KafkaEmailConsumer`**: Implementação Kafka do consumidor (Adaptador)

### Modelos de Dados

- **`EmailRequestDto`**: Request DTO com validações para entrada de dados
- **`EmailSendResponse`**: Response DTO para confirmação de envio
- **`HealthResponse`**: Response DTO para health check
- **`ApiErrorResponse`**: Response DTO para tratamento de erros
- **`ProcessedEmail`**: Modelo de domínio com metadados de processamento
- **`EmailMapper`**: Mapeador entre DTOs e modelos de domínio

### Serviços

- **`EmailService`**: Serviço de domínio para processamento de emails
- **`EmailServiceImpl`**: Implementação do serviço com lógica de negócio
- **`KafkaEmailProducer`**: Produtor de mensagens para o Kafka
- **`KafkaEmailConsumer`**: Consumidor de mensagens do Kafka
- **`MessageController`**: API REST para recebimento e processamento de mensagens

### Fluxo de Processamento

```
Cliente → EmailRequestDto → Validação → Mapeamento → ProcessedEmail → EmailService → KafkaEmailProducer → Kafka → KafkaEmailConsumer → EmailService → Processamento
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

### 2. Aguardar inicialização dos serviços
```bash
# Verificar se o Kafka está rodando
docker-compose ps
```

### 3. Verificar se aplicação está funcionando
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

**Resposta de Sucesso:**
```json
{
  "message": "Mensagem email enviada com sucesso para processamento!",
  "email": {
    "sender": "usuario@exemplo.com",
    "recipient": "destino@exemplo.com",
    "subject": "Teste de Email",
    "body": "Este é um email de teste via Kafka"
  },
  "timestamp": "2024-12-19T10:30:00Z"
}
```

### Health Check
```bash
GET /api/v1/messages/health
```

**Resposta:**
```json
{
  "status": "UP",
  "service": "Message Service",
  "timestamp": "2024-12-19T10:30:00Z"
}
```

## 🔍 Monitoramento

### Kafka UI
- **URL**: http://localhost:8080
- **Tópico**: `emails`
- **Grupo Consumer**: `email-group`
- **Funcionalidades**: Visualização de mensagens, tópicos, consumidores e produtores

### Aplicação
- **Porta**: 8082
- **Logs**: Console da aplicação
- **Formato**: Logs estruturados com informações detalhadas de processamento
- **Níveis**: DEBUG para pacotes da aplicação, INFO para Spring Kafka

### Swagger/OpenAPI
- **URL**: http://localhost:8082/swagger-ui.html
- **API Docs**: http://localhost:8082/v3/api-docs
- **Funcionalidades**: Documentação interativa da API, testes online, esquemas de dados

## 📁 Estrutura do Projeto

```
src/main/java/br/com/exemplo/mensageria/
├── MessageApplication.java              # Classe principal da aplicação
├── config/                             # Configurações da aplicação
│   └── OpenApiConfig.java             # Configuração do Swagger/OpenAPI
├── web/                               # Camada de apresentação
│   └── v1/                            # Versão 1 da API
│       ├── advice/                     # Tratamento de exceções
│       │   └── RestExceptionHandler.java # Handler global de exceções
│       └── controller/                 # Controladores REST
│           ├── dto/                    # Data Transfer Objects
│           │   ├── request/            # DTOs de requisição
│           │   │   └── EmailRequestDto.java
│           │   └── response/           # DTOs de resposta
│           │       ├── EmailSendResponse.java
│           │       ├── HealthResponse.java
│           │       └── ApiErrorResponse.java
│           └── MessageController.java  # Controlador principal
├── domain/                             # Camada de domínio
│   ├── model/                          # Modelos de domínio
│   │   └── ProcessedEmail.java        # Entidade de email processado
│   ├── port/                           # Portas (interfaces)
│   │   ├── EmailProducerPort.java     # Interface do produtor
│   │   └── EmailConsumerPort.java     # Interface do consumidor
│   ├── service/                        # Serviços de domínio
│   │   └── EmailService.java          # Interface do serviço
│   └── exception/                      # Exceções de domínio
│       └── KafkaSendException.java    # Exceção para falhas no Kafka
├── application/                        # Camada de aplicação
│   └── service/                        # Implementações de serviços
│       └── EmailServiceImpl.java      # Implementação do serviço
├── infra/                              # Camada de infraestrutura
│   └── messaging/                      # Infraestrutura de mensageria
│       └── kafka/                      # Implementação Kafka
│           ├── KafkaEmailProducer.java # Produtor de mensagens
│           └── KafkaEmailConsumer.java # Consumidor de mensagens
└── shared/                             # Código compartilhado
    ├── dto/                            # DTOs de resposta compartilhados
    │   └── response/
    │       └── ApiErrorResponse.java
    └── mapper/                         # Mapeadores
        └── EmailMapper.java            # Mapeador de emails
```

## ⚙️ Configurações

### application.yml
- **Porta**: 8082
- **Tópico Kafka**: `emails`
- **Grupo Consumer**: `email-group`
- **Serialização**: JSON para ProcessedEmail
- **Bootstrap Servers**: localhost:29092 (porta externa do Docker)
- **Trusted Packages**: Configuração para deserialização segura
- **Swagger UI**: http://localhost:8082/swagger-ui.html
- **API Docs**: http://localhost:8082/v3/api-docs

### Docker Compose
- **Kafka**: Porta 29092 (externa), 9092 (interna)
- **Kafka UI**: Porta 8080
- **Configuração**: KRaft mode habilitado para cluster standalone

## 🚨 Tratamento de Erros

### Códigos de Status HTTP
- **200**: Sucesso
- **400**: Erro de validação ou payload inválido
- **503**: Falha no Kafka (serviço indisponível)
- **500**: Erro interno do servidor

### Respostas de Erro
```json
{
  "error": "error",
  "message": "Descrição detalhada do erro",
  "timestamp": "2024-12-19T10:30:00Z"
}
```

### Tipos de Erro Tratados
- **Validação**: Campos obrigatórios e formatos
- **Payload**: JSON malformado ou inválido
- **Kafka**: Falhas na publicação de mensagens
- **Genérico**: Erros inesperados do sistema

## 🧪 Testes

### Executar Testes
```bash
# Executar todos os testes
mvn test

# Executar testes com cobertura
mvn test jacoco:report
```

### Estrutura de Testes
- **MessageApplicationTests**: Teste de contexto da aplicação
- **EmailServiceImplTest**: Testes unitários do serviço
- **Testes unitários**: Para cada camada da arquitetura
- **Testes de integração**: Para fluxos completos

## 📚 Documentação Adicional

- **Configurações Docker**: `docker-compose.yml`
- **Dependências**: `pom.xml`
- **Configurações**: `src/main/resources/application.yml`
- **Changelog**: `CHANGELOG.md`
- **Swagger UI**: http://localhost:8082/swagger-ui.html

## 📋 Regras de Versionamento

### Estratégia de Versionamento

Este projeto segue o padrão **Semantic Versioning (SemVer)** com o formato `MAJOR.MINOR.PATCH`:

- **MAJOR**: Mudanças incompatíveis na API pública
- **MINOR**: Novas funcionalidades compatíveis com versões anteriores
- **PATCH**: Correções de bugs compatíveis com versões anteriores

### Convenções de Commits

Utilizamos o padrão **Conventional Commits** para padronizar as mensagens de commit:

```
<tipo>: <descrição>
```

#### Tipos de Commit

- **feat**: Nova funcionalidade
- **fix**: Correção de bug
- **docs**: Documentação
- **style**: Formatação, ponto e vírgula, etc.
- **refactor**: Refatoração de código
- **test**: Adição ou correção de testes
- **chore**: Tarefas de build, dependências, etc.

#### Exemplos de Commits

```bash
# Nova funcionalidade
git commit -m "feat: adiciona validação de formato de email"

# Correção de bug
git commit -m "fix: corrige serialização JSON no Kafka"

# Documentação
git commit -m "docs: atualiza README com regras de versionamento"

# Refatoração
git commit -m "refactor: reorganiza estrutura de pacotes"

# Testes
git commit -m "test: adiciona testes para EmailMapper"
```

### Versionamento do Maven

O arquivo `pom.xml` deve ser atualizado conforme as regras:

```xml
<version>1.0.0</version>  <!-- Versão atual -->
```

## 🤝 Contribuição

Para contribuir com o projeto:

1. Faça um fork do repositório
2. Crie uma branch para sua feature (`git checkout -b feature/nova-funcionalidade`)
3. Commit suas mudanças (`git commit -am 'Adiciona nova funcionalidade'`)
4. Push para a branch (`git push origin feature/nova-funcionalidade`)
5. Abra um Pull Request

### Checklist para Pull Requests
- [ ] Código segue os padrões do projeto
- [ ] Testes foram adicionados/atualizados
- [ ] Documentação foi atualizada
- [ ] Build passa sem erros
- [ ] Commits seguem o padrão Conventional Commits