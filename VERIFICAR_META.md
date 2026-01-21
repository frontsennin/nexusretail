# ✅ Checklist de Verificação - Meta for Developers

Siga este checklist para garantir que tudo está configurado corretamente no Meta.

---

## 🔍 1. Verificar URL do Webhook

### Onde verificar:
1. Acesse: https://developers.facebook.com/
2. Vá em **Meus Apps** > **nexusretail** > **WhatsApp** > **Configuração**
3. Role até a seção **"Assinar os webhooks"** ou **"Subscribe to webhooks"**

### O que deve estar configurado:

**URL de callback:**
```
https://shakiest-lowell-semisentimentally.ngrok-free.dev/webhook
```

⚠️ **IMPORTANTE:**
- Deve terminar com `/webhook`
- Deve ser HTTPS (não HTTP)
- Deve ser EXATAMENTE a mesma URL do ngrok

**Verificar token:**
```
nexus_retail_verify_token_2024
```

### Se estiver diferente:
1. Clique em **"Editar"** ou **"Edit"**
2. Corrija a URL
3. Clique em **"Verificar e salvar"** ou **"Verify and save"**
4. Deve aparecer uma mensagem de sucesso

---

## 🔍 2. Verificar Campos do Webhook

### Onde verificar:
Na mesma página de Configuração, procure por:
- **"Campos do Webhook"** ou **"Webhook Fields"**
- **"Eventos"** ou **"Events"**

### O que deve estar marcado:

✅ **messages** - Para receber mensagens
✅ **message_status** - Para receber status de entrega/leitura

### Se não estiver marcado:
1. Marque as duas opções
2. Clique em **"Salvar"** ou **"Save"**

---

## 🔍 3. Verificar Status do Webhook

### Onde verificar:
Na página de Configuração, procure por:
- Um indicador de status (verde/vermelho)
- Mensagem como "Webhook ativo" ou "Webhook active"

### O que deve aparecer:
- ✅ Status verde ou "Ativo"
- ✅ Última verificação bem-sucedida

### Se aparecer erro:
- Clique em **"Editar"** novamente
- Verifique se a URL está correta
- Clique em **"Verificar e salvar"** novamente

---

## 🔍 4. Verificar Número de Telefone

### Onde verificar:
1. Vá em **WhatsApp** > **Gerenciador do WhatsApp** > **Telefones**
2. Verifique se o número `15551699079` está:
   - ✅ Conectado
   - ✅ Ativo
   - ✅ Não suspenso

### Se o número estiver inativo:
- Pode ser necessário verificar o número
- Ou configurar novamente

---

## 🔍 5. Testar o Webhook Manualmente

### No Meta for Developers:
1. Na página de Configuração do WhatsApp
2. Procure por um botão **"Testar"** ou **"Test"** ao lado do webhook
3. Ou procure por **"Enviar mensagem de teste"**

### O que deve acontecer:
- O Meta envia uma mensagem de teste
- Você deve ver nos logs do backend: `=== WEBHOOK RECEBIDO ===`

---

## 🔍 6. Verificar Logs de Webhook no Meta

### Onde verificar:
1. Na página de Configuração
2. Procure por **"Eventos do Webhook"** ou **"Webhook Events"**
3. Ou **"Logs"** ou **"Activity Log"**

### O que você deve ver:
- Lista de eventos recebidos
- Status de cada requisição (200 OK, 400, 500, etc.)
- Timestamp de cada evento

### Se aparecer erros (400, 500, etc.):
- Clique no erro para ver detalhes
- Verifique a mensagem de erro
- Pode indicar problema no backend

---

## 🔍 7. Verificar Permissões do App

### Onde verificar:
1. Vá em **Configurações do app** > **Básico**
2. Verifique se o app tem as permissões necessárias:
   - ✅ `whatsapp_business_messaging`
   - ✅ `whatsapp_business_management`

### Se não tiver:
- Pode ser necessário adicionar o produto WhatsApp novamente
- Ou solicitar revisão do app

---

## 🚨 Problemas Comuns

### Problema: "Webhook não verificado"
**Solução:**
- Verifique se a URL está correta
- Verifique se o token está correto
- Clique em "Verificar e salvar" novamente

### Problema: "Webhook inativo"
**Solução:**
- Verifique se o ngrok está rodando
- Verifique se o backend está rodando
- Teste a URL manualmente com curl

### Problema: "Erro 400/500 nos logs"
**Solução:**
- Verifique os logs do backend
- Pode ser problema de assinatura
- Ou problema no processamento

---

## ✅ Checklist Final

Marque conforme verificar:

- [ ] URL do webhook está correta: `https://shakiest-lowell-semisentimentally.ngrok-free.dev/webhook`
- [ ] Token está correto: `nexus_retail_verify_token_2024`
- [ ] Webhook está verificado e ativo
- [ ] Campos `messages` e `message_status` estão marcados
- [ ] Número de telefone está ativo
- [ ] Logs do Meta mostram requisições sendo enviadas
- [ ] Backend está rodando
- [ ] ngrok está rodando

---

**Depois de verificar tudo, envie uma nova mensagem de teste e me diga o que aparece nos logs do backend!**

