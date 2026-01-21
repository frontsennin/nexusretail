# 📱 Como Enviar Mensagem de Texto Simples

## 🎯 Objetivo:
Enviar uma mensagem de texto simples para abrir a janela de 24 horas.

---

## 📋 Passo a Passo:

### PASSO 1: Selecionar "Texto sem formatação"

1. No **passo 5**, clique no dropdown
2. Selecione: **"Aa Texto sem formatação"** (primeira opção)
3. Isso vai mudar o comando cURL

### PASSO 2: Verificar o comando cURL

Depois de selecionar "Texto sem formatação", o comando cURL deve mudar para algo como:

```bash
curl -i -X POST \
https://graph.facebook.com/v22.0/983500191513743/messages \
-H 'Authorization: Bearer <SEU_TOKEN>' \
-H 'Content-Type: application/json' \
-d '{
  "messaging_product": "whatsapp",
  "to": "",
  "type": "text",
  "text": {
    "body": "Hello! This is a test message."
  }
}'
```

### PASSO 3: Preencher o campo "to"

No JSON do comando, preencha o campo `"to"`:

```json
"to": "5511943469442"
```

### PASSO 4: Preencher o token

Substitua `<SEU_TOKEN>` ou `<YOUR_ACCESS_TOKEN>` pelo token que você gerou no passo 1.

### PASSO 5: Enviar mensagem

**Opção 1: Botão (mais fácil)**
- Clique no botão azul **"Enviar mensagem"**
- O Meta preenche automaticamente o campo `to` com o número que você adicionou

**Opção 2: Terminal**
- Copie o comando cURL completo
- Cole no terminal
- Execute

### PASSO 6: Responder no WhatsApp

1. No seu WhatsApp, você receberá a mensagem
2. **IMPORTANTE:** Responda essa mensagem!
3. Isso abre a janela de atendimento ao cliente de 24 horas

---

## 🔍 Se "Texto sem formatação" não funcionar:

### Alternativa: Usar template atual

1. Deixe "Confirmação de pedido" selecionado
2. Clique em **"Enviar mensagem"**
3. Você receberá a mensagem de template
4. **Responda essa mensagem**
5. Isso também abre a janela de 24h

---

## ✅ O que acontece depois:

1. Você recebe a mensagem no WhatsApp
2. Você responde
3. Janela de 24h abre
4. Agora mensagens reais geram webhooks!

---

**Tente selecionar "Texto sem formatação" e me diga o que aparece no comando cURL!**

