# 🕸️ Nexus Retail - SaaS de IA para WhatsApp

Sistema de automação de WhatsApp com IA para lojistas, construído com **Java 21 (Spring Boot 3.x)** + **Angular 17+** + **PostgreSQL (pgvector)**.

## 📁 Estrutura do Projeto

```
nexus-retail/
├── nexus-backend/     # Spring Boot API
├── nexus-frontend/    # Angular Dashboard
└── nexus-infra/       # Docker compose, SQL scripts, etc.
```

## 🚀 Início Rápido

### Backend (Spring Boot)

```bash
cd nexus-backend
./mvnw spring-boot:run
```

O servidor estará rodando em `http://localhost:8080`

### Frontend (Angular)

```bash
cd nexus-frontend
npm install
ng serve
```

O dashboard estará em `http://localhost:4200`

## 🔐 Webhook da Meta

Para configurar o webhook no painel da Meta:

1. Use `ngrok` para expor a porta 8080:
   ```bash
   ngrok http 8080
   ```

2. Configure no Meta for Developers:
   - URL: `https://seu-ngrok-url.ngrok.io/webhook`
   - Verify Token: (configure no `application.properties`)

## 📚 Documentação

- [Setup Inicial](./nexus-infra/docs/01_SETUP.md)
- [Arquitetura](./nexus-infra/docs/02_ARCHITECTURE.md)
- [API Reference](./nexus-infra/docs/03_API.md)

## 🛠️ Stack Tecnológico

- **Backend:** Java 21, Spring Boot 3.x, PostgreSQL, pgvector
- **Frontend:** Angular 17+, Tailwind CSS
- **Infra:** Docker, Redis, RabbitMQ
- **IA:** OpenAI/Gemini para embeddings e geração de respostas

