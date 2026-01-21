# 🚀 Guia de Setup - Nexus Retail

## Pré-requisitos

- Java 21
- Maven 3.8+
- Node.js 18+ e npm
- Docker e Docker Compose
- ngrok (para expor o webhook localmente)

## Passo 1: Configurar o Banco de Dados

```bash
cd nexus-infra
docker-compose up -d
```

Isso irá iniciar:
- PostgreSQL com pgvector na porta 5432
- Redis na porta 6379

## Passo 2: Configurar o Backend

```bash
cd nexus-backend
```

Configure as variáveis de ambiente no `application.properties` ou crie um arquivo `.env`:

```properties
WHATSAPP_VERIFY_TOKEN=seu_token_aqui
WHATSAPP_APP_SECRET=seu_app_secret_da_meta
```

Execute o backend:

```bash
./mvnw spring-boot:run
```

O servidor estará rodando em `http://localhost:8080`

## Passo 3: Expor o Webhook com ngrok

```bash
ngrok http 8080
```

Copie a URL HTTPS gerada (ex: `https://abc123.ngrok.io`)

## Passo 4: Configurar no Meta for Developers

1. Acesse [Meta for Developers](https://developers.facebook.com/)
2. Vá em "My Apps" > Seu App > WhatsApp > Configuration
3. Em "Webhook", clique em "Edit"
4. Configure:
   - **Callback URL**: `https://seu-ngrok-url.ngrok.io/webhook`
   - **Verify Token**: O mesmo valor configurado em `WHATSAPP_VERIFY_TOKEN`
5. Clique em "Verify and Save"
6. Em "Webhook fields", marque:
   - ✅ messages
   - ✅ message_status

## Passo 5: Testar o Webhook

Envie uma mensagem de teste para o número do WhatsApp Business configurado. Você deve ver os logs no console do backend confirmando o recebimento.

## Próximos Passos

- [ ] Configurar o frontend Angular
- [ ] Implementar o processamento de IA
- [ ] Criar dashboard de métricas

