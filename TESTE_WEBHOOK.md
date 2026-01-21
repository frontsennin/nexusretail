# 🧪 Como Testar se o Webhook Está Funcionando

## ✅ O que já sabemos:
- ✅ Backend está rodando na porta 8080
- ✅ ngrok está expondo o webhook
- ✅ Backend está acessível via ngrok
- ✅ Webhook configurado no Meta
- ✅ Loja cadastrada no banco

## ❓ O que precisamos verificar:

### 1. Verificar se o backend está recebendo os webhooks

**Quando você enviar uma mensagem, olhe o terminal do backend.** Você deve ver logs como:

```
=== WEBHOOK RECEBIDO ===
Signature: Presente
Payload recebido (primeiros 500 chars): {...}
✅ Assinatura válida. Processando webhook...
✅ Webhook processado com sucesso!
```

**Se NÃO aparecer nada:**
- O webhook não está chegando no backend
- Pode ser que o ngrok tenha mudado de URL
- Ou o Meta não está enviando para a URL correta

### 2. Verificar a URL do ngrok

**No terminal do ngrok, verifique a URL atual:**
- Deve mostrar algo como: `Forwarding https://xxxxx.ngrok-free.dev -> http://localhost:8080`
- **Essa URL deve ser EXATAMENTE a mesma** configurada no Meta

### 3. Verificar no Meta

**No Meta for Developers:**
1. Vá em WhatsApp > Configuração
2. Verifique a "URL de callback"
3. Deve ser: `https://shakiest-lowell-semisentimentally.ngrok-free.dev/webhook`
4. Se for diferente, atualize!

### 4. Teste manual

**Envie uma mensagem de teste e IMEDIATAMENTE:**
1. Olhe o terminal do backend
2. Procure por `=== WEBHOOK RECEBIDO ===`
3. Se aparecer, está funcionando!
4. Se não aparecer, o webhook não está chegando

---

## 🔍 Diagnóstico:

### Se os logs aparecem mas não salva no banco:
- Problema no processamento
- Verifique se há erros nos logs
- Verifique se o `phone_number_id` está correto

### Se os logs NÃO aparecem:
- Webhook não está chegando no backend
- Verifique a URL do ngrok
- Verifique se o ngrok ainda está rodando
- Verifique se a URL no Meta está correta

---

## 📝 Próximos Passos:

1. **Envie uma nova mensagem de teste**
2. **Olhe o terminal do backend imediatamente**
3. **Me diga o que aparece nos logs**

Se aparecer `=== WEBHOOK RECEBIDO ===`, está funcionando e podemos investigar por que não está salvando.

Se NÃO aparecer nada, o problema é que o webhook não está chegando no backend.

