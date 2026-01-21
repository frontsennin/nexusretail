# 🔍 Diagnóstico: Webhook não está chegando no backend

## ✅ O que sabemos:
- ✅ Meta está enviando webhooks (visto no painel)
- ✅ Payload está correto (mensagem "sfasdfasdf" do FrontSennin)
- ✅ Webhook está ativado no Meta
- ❌ Backend não está recebendo

## 🔍 Possíveis causas:

### 1. URL do webhook no Meta está errada

**Verificar:**
1. No Meta for Developers > WhatsApp > Configuração
2. Verifique a "URL de callback"
3. Deve ser EXATAMENTE: `https://shakiest-lowell-semisentimentally.ngrok-free.dev/webhook`

**Se estiver diferente:**
- Clique em "Editar"
- Corrija para: `https://shakiest-lowell-semisentimentally.ngrok-free.dev/webhook`
- Clique em "Verificar e salvar"

### 2. ngrok não está encaminhando

**Verificar:**
1. Abra no navegador: http://127.0.0.1:4040
2. Clique em "Requests"
3. Procure por requisições POST para `/webhook`
4. **Se NÃO aparecer requisições:**
   - O Meta não está conseguindo acessar o ngrok
   - Pode ser problema de rede/firewall
   - Ou URL errada no Meta

**Se aparecer requisições mas com erro:**
- Clique na requisição para ver detalhes
- Verifique o status code (200, 400, 500, etc.)
- Veja a resposta do backend

### 3. Backend não está processando

**Verificar logs do backend:**
- Olhe o terminal onde o backend está rodando
- Procure por `=== WEBHOOK RECEBIDO ===`
- **Se não aparecer nada:**
  - O webhook não está chegando no backend
  - Verifique se o backend está realmente rodando

### 4. Problema de assinatura

**Se aparecer nos logs:**
```
❌ Assinatura inválida! Rejeitando webhook.
```

**Solução:**
- Configure o `WHATSAPP_APP_SECRET` no backend
- Ou desabilite temporariamente a validação para teste

---

## 🧪 Teste Manual:

### Teste 1: Verificar se ngrok está recebendo

1. Abra: http://127.0.0.1:4040
2. Clique em "Requests"
3. Envie uma nova mensagem
4. Veja se aparece uma nova requisição

**Se aparecer:**
- ngrok está recebendo ✅
- Problema pode ser no backend

**Se NÃO aparecer:**
- Meta não está conseguindo acessar o ngrok ❌
- Verifique URL no Meta

### Teste 2: Verificar se backend está acessível

Execute no terminal:
```bash
curl -v http://localhost:8080/webhook
```

**Deve retornar erro 400** (porque faltam parâmetros, mas isso é normal)

**Se não retornar nada:**
- Backend não está rodando ❌
- Reinicie o backend

### Teste 3: Verificar URL completa

Execute:
```bash
curl -v "https://shakiest-lowell-semisentimentally.ngrok-free.dev/webhook?hub.mode=subscribe&hub.verify_token=nexus_retail_verify_token_2024&hub.challenge=test123"
```

**Deve retornar:** `test123`

**Se não retornar:**
- ngrok não está funcionando ❌
- Ou URL está errada

---

## 🔧 Soluções:

### Solução 1: Verificar e corrigir URL no Meta

1. Acesse: https://developers.facebook.com/
2. WhatsApp > Configuração
3. Verifique a URL de callback
4. Se estiver diferente, corrija e salve

### Solução 2: Reiniciar ngrok

1. Pare o ngrok (Ctrl+C)
2. Inicie novamente: `ngrok http 8080`
3. Copie a NOVA URL
4. Atualize no Meta

### Solução 3: Reiniciar backend

1. Pare o backend (Ctrl+C)
2. Inicie novamente: `./mvnw spring-boot:run`
3. Aguarde iniciar completamente
4. Teste novamente

---

## 📋 Checklist de Verificação:

- [ ] URL no Meta está correta: `https://shakiest-lowell-semisentimentally.ngrok-free.dev/webhook`
- [ ] ngrok está rodando e mostra a URL correta
- [ ] Backend está rodando na porta 8080
- [ ] Interface do ngrok (http://127.0.0.1:4040) mostra requisições
- [ ] Logs do backend mostram `=== WEBHOOK RECEBIDO ===`
- [ ] Webhook está verificado no Meta (status verde)

---

**Me diga:**
1. A URL no Meta está correta?
2. Aparecem requisições no ngrok (http://127.0.0.1:4040)?
3. O que aparece nos logs do backend quando você envia uma mensagem?

