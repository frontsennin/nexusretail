# 📱 Configurar Número Real do WhatsApp Business

## ✅ Vantagens de usar número real:

1. **Webhooks funcionam normalmente**
   - Mensagens reais geram webhooks
   - Respostas de clientes geram webhooks
   - Status de entrega/leitura funcionam

2. **Testes reais**
   - Você pode testar com seu próprio número
   - Clientes reais podem enviar mensagens
   - Comportamento idêntico à produção

3. **Sem limitações de teste**
   - Números de teste têm muitas limitações
   - Números reais funcionam completamente

---

## ⚠️ Considerações Importantes:

### 1. Custos

O Meta cobra por mensagens enviadas:
- **Conversas gratuitas:** Primeiras 1000 conversas/mês são gratuitas
- **Após 1000:** Cobra por mensagem enviada
- **Preços variam por país** (geralmente centavos por mensagem)

**Para desenvolvimento/teste:**
- Você pode usar apenas mensagens recebidas (gratuitas)
- Ou enviar poucas mensagens (dentro do limite gratuito)

### 2. Verificação do Número

Você precisa:
- Ter um número de telefone real (celular ou fixo)
- Poder receber SMS/código de verificação
- Verificar o número no Meta

### 3. Configuração de Pagamento

Para números reais:
- Precisa adicionar método de pagamento no Meta
- Pode ser cartão de crédito
- O Meta só cobra quando você envia mensagens

---

## 🚀 Passo a Passo para Configurar:

### Passo 1: Verificar Número no Meta

1. Acesse: https://developers.facebook.com/
2. Vá em: **WhatsApp** > **Gerenciador do WhatsApp** > **Telefones**
3. Clique em **"Adicionar número de telefone"** ou **"Add phone number"**
4. Siga o processo de verificação:
   - Digite seu número
   - Receba código por SMS
   - Verifique o número

### Passo 2: Configurar Pagamento (Opcional para Teste)

**Se quiser apenas receber mensagens (gratuitas):**
- Não precisa configurar pagamento imediatamente
- Só precisa quando for enviar mensagens

**Se quiser enviar mensagens:**
1. Vá em: **WhatsApp** > **Configuração**
2. Procure por **"Adicionar forma de pagamento"** ou **"Add payment method"**
3. Adicione cartão de crédito
4. O Meta só cobra quando você envia mensagens

### Passo 3: Obter Phone Number ID e WABA ID

Depois de verificar o número:

1. Vá em: **WhatsApp** > **Gerenciador do WhatsApp** > **Telefones**
2. Clique no número verificado
3. Copie:
   - **Phone Number ID** (ID do número de telefone)
   - **WABA ID** (ID da conta comercial)

### Passo 4: Atualizar no Banco de Dados

Execute:

```bash
docker exec -it nexus-postgres psql -U nexususer -d nexusretail
```

Depois:

```sql
-- Atualizar a loja existente ou criar nova
UPDATE stores 
SET 
  phone_number_id = 'NOVO_PHONE_NUMBER_ID',
  waba_id = 'NOVO_WABA_ID',
  api_key = 'NOVO_ACCESS_TOKEN',
  updated_at = NOW()
WHERE id = 1;

-- Ou criar nova loja
INSERT INTO stores (name, waba_id, phone_number_id, api_key, status, created_at, updated_at)
VALUES (
  'Loja Real',
  'NOVO_WABA_ID',
  'NOVO_PHONE_NUMBER_ID',
  'NOVO_ACCESS_TOKEN',
  'ACTIVE',
  NOW(),
  NOW()
);
```

### Passo 5: Testar

1. Envie uma mensagem do seu WhatsApp para o número verificado
2. Verifique:
   - ngrok → deve aparecer requisição
   - Backend → deve aparecer `=== WEBHOOK RECEBIDO ===`
   - Banco → mensagem deve ser salva

---

## 💰 Custos Estimados:

### Para Desenvolvimento/Teste:

**Se você só receber mensagens:**
- ✅ **GRATUITO** - Mensagens recebidas são sempre gratuitas

**Se você enviar mensagens:**
- Primeiras 1000 conversas/mês: **GRATUITO**
- Após 1000: ~R$ 0,01 - R$ 0,05 por mensagem (varia por país)

**Para desenvolvimento:**
- Você provavelmente não vai passar de 1000 mensagens
- Então é praticamente **GRATUITO**

---

## 🎯 Recomendação:

### Para Desenvolvimento:

1. **Verifique um número real** (pode ser seu número pessoal)
2. **NÃO configure pagamento ainda** (se só for receber mensagens)
3. **Teste recebendo mensagens** (gratuito)
4. **Quando precisar enviar**, configure pagamento

### Para Produção:

1. **Verifique número comercial**
2. **Configure pagamento**
3. **Configure webhook**
4. **Pronto para usar!**

---

## ⚠️ Importante:

- **Números reais são permanentes** (não expiram como números de teste)
- **Você pode usar seu número pessoal** para desenvolvimento
- **Pode ter múltiplos números** na mesma conta
- **Pode desativar número** a qualquer momento

---

**Quer que eu te ajude a configurar o número real? Me diga quando tiver verificado o número e eu te ajudo a atualizar no banco!**

