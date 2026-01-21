# 🚀 Quick Start - Nexus Retail

Guia rápido para colocar o sistema em funcionamento.

## 1. Iniciar Infraestrutura

```bash
cd nexus-infra
docker-compose up -d
```

Isso inicia PostgreSQL e Redis.

## 2. Configurar Backend

```bash
cd nexus-backend
```

Configure as variáveis de ambiente (opcional, valores padrão já estão no `application.properties`):

```bash
export WHATSAPP_VERIFY_TOKEN=seu_token_aqui
export WHATSAPP_APP_SECRET=seu_app_secret_da_meta
```

Execute:

```bash
./mvnw spring-boot:run
```

O backend estará em `http://localhost:8080`

## 3. Expor Webhook (ngrok)

Em outro terminal:

```bash
ngrok http 8080
```

Copie a URL HTTPS (ex: `https://abc123.ngrok.io`)

## 4. Configurar no Meta for Developers

1. Acesse https://developers.facebook.com/
2. Vá em **My Apps** > Seu App > **WhatsApp** > **Configuration**
3. Em **Webhook**, clique em **Edit**
4. Configure:
   - **Callback URL**: `https://seu-ngrok-url.ngrok.io/webhook`
   - **Verify Token**: O mesmo de `WHATSAPP_VERIFY_TOKEN` (padrão: `nexus_retail_verify_token_2024`)
5. Clique em **Verify and Save**
6. Em **Webhook fields**, marque:
   - ✅ `messages`
   - ✅ `message_status`

## 5. Testar

Envie uma mensagem para o número do WhatsApp Business configurado. Você verá os logs no console do backend.

## 6. Frontend (Opcional)

```bash
cd nexus-frontend
npm install
npm start
```

Acesse `http://localhost:4200`

## ✅ Pronto!

O webhook está funcionando e recebendo mensagens. Próximos passos:

- [ ] Implementar processamento de IA
- [ ] Criar dashboard completo
- [ ] Adicionar upload de catálogo

