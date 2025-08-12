# Changelog

Todas as mudanças notáveis neste projeto serão documentadas neste arquivo.

O formato é baseado em [Keep a Changelog](https://keepachangelog.com/pt-BR/1.0.0/),
e este projeto adere ao [Semantic Versioning](https://semver.org/lang/pt-BR/).

## [1.0.0] - 2025-08-12

### Added
- **Sistema de Mensageria Completo**: Implementação inicial do sistema de mensageria assíncrona
- **Arquitetura**: Estrutura baseada em Ports & Adapters para separação clara de responsabilidades
- **API REST**: Endpoint para envio de emails (`POST /api/v1/messages/email`)
- **Health Check**: Endpoint para verificação de status do serviço (`GET /api/v1/messages/health`)
- **Produção de Mensagens**: Sistema de produção de mensagens para tópico Kafka
- **Consumo Assíncrono**: Processamento automático de mensagens via consumidor Kafka
- **Validações**: Sistema de validação automática para campos obrigatórios e formatos
- **DTOs**: Data Transfer Objects para entrada e saída de dados
- **Mapeamento**: Sistema de conversão entre DTOs e modelos de domínio
- **Tratamento de Erros**: Respostas padronizadas e logs estruturados
- **Monitoramento**: Interface web Kafka UI para acompanhamento de mensagens
- **Docker Compose**: Ambiente completo com Kafka e Kafka UI
- **Configurações**: Arquivo de configuração YAML com todas as configurações necessárias

### Arquitetura
- **Camada Web**: Controladores REST e DTOs de apresentação
- **Camada de Domínio**: Modelos, serviços e regras de negócio
- **Camada de Aplicação**: Implementações de serviços de domínio
- **Camada de Infraestrutura**: Implementações concretas do Kafka
- **Camada Compartilhada**: Mappers e DTOs de resposta reutilizáveis

---

## Como Contribuir

Para contribuir com o projeto:

1. **Fork** o repositório
2. **Crie** uma branch para sua feature
3. **Commit** suas mudanças seguindo Conventional Commits
4. **Push** para a branch
5. **Abra** um Pull Request

### Padrões de Commit
```
feat: nova funcionalidade
fix: correção de bug
docs: documentação
style: formatação
refactor: refatoração
test: testes
chore: tarefas de build
```

### Checklist para Contribuição
- [ ] Código segue os padrões do projeto
- [ ] Testes foram adicionados/atualizados
- [ ] Documentação foi atualizada
- [ ] Build passa sem erros
- [ ] Commits seguem o padrão Conventional Commits
- [ ] Logs seguem o padrão com emojis
- [ ] Validações estão implementadas adequadamente

---

## Links Úteis

- [Keep a Changelog](https://keepachangelog.com/pt-BR/1.0.0/)
- [Semantic Versioning](https://semver.org/lang/pt-BR/)
- [Conventional Commits](https://www.conventionalcommits.org/pt-br/)
- [Spring Boot](https://spring.io/projects/spring-boot)
- [Apache Kafka](https://kafka.apache.org/)
- [Docker](https://www.docker.com/)
- [Arquitetura Hexagonal](https://martinfowler.com/articles/ports-and-adapters.html)
