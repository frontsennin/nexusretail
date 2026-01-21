# 🧪 Como Testar o Webhook Manualmente

## Método 1: Via Interface do Meta

1. Acesse: https://developers.facebook.com/
2. Vá em **Meus Apps** > **nexusretail** > **WhatsApp** > **Configuração**
3. Na seção do webhook, procure por:
   - **"Enviar mensagem de teste"** ou **"Send test message"**
   - **"Testar webhook"** ou **"Test webhook"**
   - Um botão de teste

4. Clique no botão de teste
5. Olhe o terminal do backend - deve aparecer `=== WEBHOOK RECEBIDO ===`

---

## Método 2: Verificar Logs no Meta

1. Na mesma página de Configuração
2. Procure por **"Eventos do Webhook"** ou **"Webhook Events"**
3. Você verá uma tabela com:
   - Timestamp
   - Campo do webhook
   - Payload
   - Status da resposta

4. **Se aparecer status 200 OK:**
   - O webhook está chegando no backend
   - O backend está respondendo corretamente
   - Mas pode não estar salvando (problema no processamento)

5. **Se aparecer status 400/500:**
   - Há um erro no backend
   - Verifique os logs do backend para ver o erro

---

## Método 3: Enviar Mensagem Real

1. Envie uma mensagem de teste para o número `15551699079`
2. **IMEDIATAMENTE** olhe o terminal do backend
3. Você deve ver:
   ```
   === WEBHOOK RECEBIDO ===
   Signature: Presente
   Payload recebido (primeiros 500 chars): {...}
   ✅ Assinatura válida. Processando webhook...
   ```

4. **Se aparecer isso:**
   - Webhook está chegando ✅
   - Se não salvar, problema no processamento

5. **Se NÃO aparecer nada:**
   - Webhook não está chegando ❌
   - Verifique URL no Meta
   - Verifique se ngrok está rodando

---

## Método 4: Verificar Interface do ngrok

1. Abra no navegador: http://127.0.0.1:4040
2. Você verá a interface do ngrok
3. Clique em **"Requests"** ou **"Requisições"**
4. Você verá todas as requisições que passaram pelo ngrok
5. Procure por requisições para `/webhook`
6. **Se aparecer requisições:**
   - O Meta está enviando ✅
   - Verifique se o backend está processando

7. **Se NÃO aparecer requisições:**
   - O Meta não está enviando ❌
   - Problema na configuração do Meta

---

## 🔍 Diagnóstico Rápido

### Se no ngrok aparecer requisições mas não salvar:
- Problema no processamento do backend
- Verifique logs do backend para erros

### Se no ngrok NÃO aparecer requisições:
- Meta não está enviando
- Verifique configuração do webhook no Meta
- Verifique se os campos estão marcados

### Se no backend aparecer logs mas não salvar:
- Problema no código de processamento
- Verifique se há erros nos logs
- Verifique se o `phone_number_id` está correto

---

**Use esses métodos para diagnosticar onde está o problema!**

