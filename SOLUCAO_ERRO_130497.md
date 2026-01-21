# 🚨 Erro 130497: Conta Restrita por País

## ❌ Problema Identificado:

```
"status": "failed"
"code": 130497
"title": "Business account is restricted from messaging users in this country."
```

**Significado:**
- A conta do WhatsApp Business está restrita de enviar mensagens para o Brasil
- Isso é comum com contas de teste do Meta
- Contas de teste têm limitações geográficas

---

## ✅ Soluções:

### Solução 1: Usar Número de Teste do Meta (Temporário)

**Para desenvolvimento/teste:**
- Use o número de teste que o Meta fornece: `+1 555 169 9079`
- Adicione esse número como destinatário
- Envie mensagem para esse número
- Isso funciona porque é número de teste para número de teste

**Limitação:**
- Só funciona entre números de teste
- Não funciona para números reais

### Solução 2: Verificar Número Real (Recomendado)

**Para produção:**
1. **Verifique um número real do WhatsApp Business**
   - Não pode ser número de teste
   - Precisa ser um número verificado

2. **Configurar Pagamento (Opcional)**
   - Para números reais, pode precisar de método de pagamento
   - Mas receber mensagens é GRATUITO

3. **Com número real:**
   - Pode enviar para qualquer país
   - Sem restrições geográficas
   - Webhooks funcionam normalmente

### Solução 3: Usar Número de Outro País (Temporário)

**Se você tiver acesso a número de outro país:**
- Adicione número de país permitido
- Teste com esse número
- Mas ainda é limitado

---

## 🎯 Recomendação Imediata:

### Para Continuar Testando AGORA:

1. **Use o número de teste do Meta:**
   - No passo 3, adicione: `15551699079` (número de teste)
   - Envie mensagem para esse número
   - Você pode verificar no webhook que chegou

2. **Ou teste recebendo mensagens:**
   - Envie mensagem do seu WhatsApp para o número de teste
   - Isso deve gerar webhook
   - Testa o recebimento (não o envio)

### Para Produção:

1. **Verifique um número real**
2. **Configure pagamento** (se necessário)
3. **Com número real, tudo funciona**

---

## 📋 O que fazer agora:

### Opção 1: Testar Recebimento (Funciona)

1. Do seu WhatsApp, envie mensagem para: `+1 555 169 9079`
2. Verifique:
   - ngrok → Aparece requisição POST
   - Backend → Aparece `=== WEBHOOK RECEBIDO ===`
   - Banco → Mensagem salva

### Opção 2: Usar Número de Teste como Destinatário

1. No passo 3, adicione: `15551699079`
2. Envie mensagem para esse número
3. Verifique no webhook que chegou

### Opção 3: Verificar Número Real (Melhor Solução)

1. Siga o guia para verificar número real
2. Com número real, pode enviar para qualquer país

---

## 🔍 Status Atual:

- ✅ cURL funciona
- ✅ Webhook recebe (status: failed, mas recebe)
- ✅ Backend processa
- ❌ Mensagem não chega no WhatsApp (restrição geográfica)

**Isso é normal para contas de teste!**

---

**Quer testar recebendo mensagens? Envie do seu WhatsApp para o número de teste e veja se chega no webhook!**

