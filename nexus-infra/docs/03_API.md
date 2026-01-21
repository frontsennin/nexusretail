# 📡 API Reference - Nexus Retail

## Webhook Endpoints

### GET /webhook
Verificação de inscrição do webhook pela Meta.

**Query Parameters:**
- `hub.mode` (required): Deve ser "subscribe"
- `hub.verify_token` (required): Token configurado
- `hub.challenge` (required): String aleatória a ser retornada

**Response:**
- `200 OK`: Retorna o `hub.challenge` se verificação for bem-sucedida
- `403 Forbidden`: Token inválido ou mode incorreto

**Exemplo:**
```
GET /webhook?hub.mode=subscribe&hub.verify_token=nexus_retail_verify_token_2024&hub.challenge=1234567890
```

### POST /webhook
Recebe eventos do WhatsApp (mensagens, status, etc).

**Headers:**
- `X-Hub-Signature-256` (required): Assinatura HMAC SHA-256 do payload

**Body:**
JSON com estrutura do webhook da Meta (ver documentação oficial)

**Response:**
- `200 OK`: Webhook processado com sucesso
- `401 Unauthorized`: Assinatura inválida
- `500 Internal Server Error`: Erro ao processar

## Estrutura de Payload

### Mensagem Recebida
```json
{
  "object": "whatsapp_business_account",
  "entry": [{
    "id": "WHATSAPP_BUSINESS_ACCOUNT_ID",
    "changes": [{
      "value": {
        "messaging_product": "whatsapp",
        "metadata": {
          "display_phone_number": "15550555555",
          "phone_number_id": "PHONE_NUMBER_ID"
        },
        "messages": [{
          "from": "5511999999999",
          "id": "wamid.xxx",
          "timestamp": "1234567890",
          "type": "text",
          "text": {
            "body": "Olá, vocês têm produtos para festa?"
          }
        }]
      },
      "field": "messages"
    }]
  }]
}
```

### Status de Mensagem
```json
{
  "statuses": [{
    "id": "wamid.xxx",
    "status": "delivered",
    "timestamp": "1234567890",
    "recipient_id": "5511999999999"
  }]
}
```

## Próximos Endpoints (Futuro)

- `POST /api/stores`: Criar loja
- `GET /api/stores`: Listar lojas
- `GET /api/stores/{id}/messages`: Mensagens de uma loja
- `GET /api/stores/{id}/customers`: Clientes de uma loja
- `POST /api/stores/{id}/products`: Upload de catálogo
- `GET /api/stores/{id}/metrics`: Métricas de vendas

