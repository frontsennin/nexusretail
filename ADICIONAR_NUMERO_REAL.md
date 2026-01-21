# 📱 Como Adicionar Número Real do WhatsApp Business

## 🎯 Objetivo:
Verificar um número real do WhatsApp para poder receber mensagens reais e gerar webhooks normalmente.

---

## 📋 PASSO A PASSO COMPLETO:

### PASSO 1: Acessar Gerenciador do WhatsApp

1. Acesse: **https://developers.facebook.com/**
2. Vá em: **Meus Apps** > Seu App > **WhatsApp** > **Gerenciador do WhatsApp**
3. Ou acesse diretamente: **WhatsApp** > **Gerenciador do WhatsApp** > **Telefones**

### PASSO 2: Adicionar Número de Telefone

1. Na página de **Telefones**, procure por:
   - **"Adicionar número de telefone"** ou **"Add phone number"**
   - Ou um botão **"+"** ou **"Adicionar"**

2. Clique no botão

### PASSO 3: Selecionar Método de Verificação

1. Você verá opções:
   - **"Verificar via SMS"** ou **"Verify via SMS"**
   - **"Verificar via Ligação"** ou **"Verify via Call"**

2. Escolha **SMS** (mais comum)

### PASSO 4: Inserir Número

1. Digite seu número de telefone
   - **Formato:** Código do país + DDD + Número
   - **Exemplo:** `5511943469442`
     - `55` = Brasil
     - `11` = DDD
     - `943469442` = Número
   - **Sem espaços, parênteses ou hífens**

2. Clique em **"Avançar"** ou **"Next"**

### PASSO 5: Receber e Inserir Código

1. Você receberá um código por SMS
2. Digite o código no campo
3. Clique em **"Verificar"** ou **"Verify"**

### PASSO 6: Configurar Nome do Negócio

1. Você será solicitado a:
   - **Nome do negócio** (ex: "Minha Loja")
   - **Categoria do negócio** (selecione uma categoria)
   - **Descrição** (opcional)

2. Preencha e clique em **"Salvar"** ou **"Save"**

### PASSO 7: Obter Dados do Número Verificado

Depois de verificar:

1. Volte para: **Telefones**
2. Clique no número que você acabou de verificar
3. **Copie:**
   - **Phone Number ID** (ID do número de telefone)
   - Anote também o número completo

### PASSO 8: Obter WABA ID (se diferente)

1. No topo direito, no dropdown da conta
2. Verifique o **WABA ID**
3. Se for diferente do anterior, copie o novo

### PASSO 9: Gerar Novo Access Token

1. Vá em: **WhatsApp** > **Configuração**
2. Gere um novo **Access Token**
3. **Copie o token**

### PASSO 10: Atualizar no Banco de Dados

Execute:

```bash
docker exec -it nexus-postgres psql -U nexususer -d nexusretail
```

Depois:

```sql
-- Atualizar a loja existente
UPDATE stores 
SET 
  phone_number_id = 'NOVO_PHONE_NUMBER_ID',
  waba_id = 'NOVO_WABA_ID',  -- Se for diferente
  api_key = 'NOVO_ACCESS_TOKEN',
  updated_at = NOW()
WHERE id = 1;

-- Verificar
SELECT id, name, phone_number_id, waba_id, status FROM stores WHERE id = 1;
```

---

## ⚠️ IMPORTANTE:

### Sobre Números Reais:

1. **Você pode usar seu número pessoal**
   - Para desenvolvimento/teste, seu número pessoal funciona
   - Não precisa ser número comercial

2. **Números reais são permanentes**
   - Não expiram como números de teste
   - Você pode usar para sempre

3. **Custos:**
   - **Receber mensagens:** GRATUITO
   - **Enviar mensagens:** Primeiras 1000 conversas/mês são GRATUITAS
   - Para desenvolvimento, provavelmente não vai gastar nada

### Sobre Verificação:

1. **Você precisa ter acesso ao número**
   - Precisa receber SMS ou atender ligação
   - O número precisa estar ativo

2. **Pode levar alguns minutos**
   - O código pode demorar alguns segundos/minutos para chegar
   - Se não chegar, tente novamente ou use ligação

3. **Um número pode ser verificado em múltiplos apps**
   - Mas cada app precisa verificar separadamente

---

## 🧪 Depois de Verificar:

### Teste Rápido:

1. Envie uma mensagem do seu WhatsApp para o número verificado
2. Verifique:
   - **ngrok** → Deve aparecer requisição POST
   - **Backend** → Deve aparecer `=== WEBHOOK RECEBIDO ===`
   - **Banco** → Mensagem deve ser salva

---

## 📝 Checklist:

- [ ] Número inserido corretamente (formato: código país + DDD + número)
- [ ] Código recebido por SMS
- [ ] Código inserido e verificado
- [ ] Nome do negócio configurado
- [ ] Phone Number ID copiado
- [ ] WABA ID verificado
- [ ] Access Token gerado
- [ ] Dados atualizados no banco
- [ ] Teste enviando mensagem real

---

**Siga esses passos e me avise quando tiver verificado o número! Depois eu te ajudo a atualizar no banco.**

