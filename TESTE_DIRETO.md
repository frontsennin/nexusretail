# 🧪 Teste Direto - Identificar o Problema

Vamos fazer um teste passo a passo para identificar exatamente onde está o problema.

---

## 📋 Teste 1: Mensagem via API do Meta

### O que fazer:
1. No Meta, na página de teste (passo 6)
2. Clique em **"Enviar mensagem"**
3. **IMEDIATAMENTE** faça:

### Verificações simultâneas:

**A) Interface do ngrok:**
- Abra: http://127.0.0.1:4040
- Clique em "Requests"
- **Aparece uma nova requisição POST para `/webhook`?**
  - ✅ Sim → Meta está enviando, ngrok está recebendo
  - ❌ Não → Meta não está enviando OU URL errada

**B) Terminal do backend:**
- Olhe o terminal onde o backend está rodando
- **Aparece `=== WEBHOOK RECEBIDO ===`?**
  - ✅ Sim → Webhook chegou no backend
  - ❌ Não → Webhook não chegou no backend

**C) Banco de dados:**
- Execute: `docker exec -it nexus-postgres psql -U nexususer -d nexusretail -c "SELECT COUNT(*) FROM messages;"`
- **Aumentou o contador?**
  - ✅ Sim → Mensagem foi salva
  - ❌ Não → Mensagem não foi salva (problema no processamento)

---

## 📋 Teste 2: Responder Mensagem no WhatsApp

### O que fazer:
1. No seu WhatsApp, você receberá a mensagem de template
2. Responda essa mensagem
3. **IMEDIATAMENTE** faça as mesmas verificações acima

---

## 📋 Teste 3: Enviar Mensagem Direta

### O que fazer:
1. Do seu WhatsApp pessoal, envie uma mensagem para `15551699079`
2. **IMEDIATAMENTE** faça as mesmas verificações acima

---

## 🔍 Resultados Esperados:

### Cenário A: Tudo Funciona
- ✅ ngrok mostra requisição
- ✅ Backend mostra log
- ✅ Mensagem salva no banco

### Cenário B: Meta não está enviando
- ❌ ngrok NÃO mostra requisição
- ❌ Backend NÃO mostra log
- **Causa:** URL errada OU webhook não ativo

### Cenário C: ngrok recebe mas backend não
- ✅ ngrok mostra requisição
- ❌ Backend NÃO mostra log
- **Causa:** Problema no ngrok ou backend não está rodando

### Cenário D: Backend recebe mas não salva
- ✅ ngrok mostra requisição
- ✅ Backend mostra log
- ❌ Mensagem NÃO salva no banco
- **Causa:** Problema no processamento (phone_number_id não encontrado, etc.)

---

## 🎯 Me Diga:

Depois de fazer os 3 testes acima, me diga:

1. **Teste 1 (via API):**
   - Apareceu no ngrok? (Sim/Não)
   - Apareceu no backend? (Sim/Não)
   - Foi salva no banco? (Sim/Não)

2. **Teste 2 (responder):**
   - Apareceu no ngrok? (Sim/Não)
   - Apareceu no backend? (Sim/Não)
   - Foi salva no banco? (Sim/Não)

3. **Teste 3 (mensagem direta):**
   - Apareceu no ngrok? (Sim/Não)
   - Apareceu no backend? (Sim/Não)
   - Foi salva no banco? (Sim/Não)

Com essas respostas, posso identificar exatamente onde está o problema e como resolver!

