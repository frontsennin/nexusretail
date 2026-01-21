# 🏗️ Arquitetura - Nexus Retail

## Visão Geral

O Nexus Retail é um SaaS multi-tenant que permite lojistas automatizarem o atendimento no WhatsApp usando IA.

## Stack Tecnológico

### Backend
- **Java 21**: Linguagem principal
- **Spring Boot 3.2**: Framework web e injeção de dependências
- **Spring Data JPA**: Persistência de dados
- **PostgreSQL + pgvector**: Banco de dados relacional com suporte a vetores para RAG
- **Lombok**: Redução de boilerplate

### Frontend
- **Angular 17+**: Framework SPA
- **Tailwind CSS**: Estilização utilitária
- **TypeScript**: Tipagem estática

### Infraestrutura
- **Docker Compose**: Orquestração de serviços
- **PostgreSQL**: Banco de dados principal
- **Redis**: Cache e sessões (futuro)
- **RabbitMQ**: Filas de mensagens (futuro)

## Arquitetura de Dados

### Entidades Principais

#### Store (Loja)
- Representa uma loja cadastrada no sistema
- Contém credenciais da Meta (WABA ID, Phone Number ID, API Key)
- Status: ACTIVE, INACTIVE, SUSPENDED

#### Customer (Cliente)
- Cliente que interage via WhatsApp
- Relacionado a uma Store
- Phone único por Store

#### Message (Mensagem)
- Todas as mensagens trocadas
- Direção: IN (recebida) ou OUT (enviada)
- Status: RECEIVED, SENT, DELIVERED, READ, FAILED
- Relacionada a Customer e Store

## Fluxo de Mensagens

```
WhatsApp → Meta Cloud API → Webhook → Nexus Backend
                                              ↓
                                    Validação de Assinatura
                                              ↓
                                    Processamento de Mensagem
                                              ↓
                                    Persistência no Banco
                                              ↓
                                    Processamento de IA (futuro)
                                              ↓
                                    Resposta ao Cliente
```

## Segurança

### Validação de Webhook
- **X-Hub-Signature-256**: Validação HMAC SHA-256
- Garante que as requisições vêm da Meta
- App Secret configurado via variável de ambiente

### Multi-Tenancy
- Isolamento por `phone_number_id`
- Cada loja tem seu próprio contexto
- Dados isolados no banco de dados

## Próximas Fases

1. **Motor de IA (RAG)**
   - Embeddings de produtos
   - Busca semântica com pgvector
   - Geração de respostas com Gemini/OpenAI

2. **Cache e Performance**
   - Redis para contexto de conversa
   - Cache de embeddings

3. **Filas**
   - RabbitMQ para processamento assíncrono
   - Retry automático de mensagens falhas

4. **Dashboard**
   - Métricas de vendas
   - Configuração de personalidade da IA
   - Upload de catálogo

