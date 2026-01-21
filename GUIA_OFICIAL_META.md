# 📚 Guia Baseado na Documentação Oficial do Meta

Este guia segue a documentação oficial do Meta para configurar a API do WhatsApp corretamente.

---

## ✅ O que já fizemos:

- [x] Etapa 1: Criar app e configurar com WhatsApp
- [x] Etapa 3: Configurar webhook (parcialmente)
- [ ] Etapa 2: Enviar primeira mensagem de modelo ⚠️ **FALTANDO**
- [ ] Etapa 4: Criar usuário do sistema e token permanente ⚠️ **IMPORTANTE**
- [ ] Etapa 5: Enviar mensagem não-modelo

---

## 🎯 ETAPA 2: Enviar Primeira Mensagem de Modelo

**Por que é importante:**
- Abre a "janela de atendimento ao cliente" de 24 horas
- Permite receber mensagens reais
- Necessário para webhooks funcionarem com mensagens reais

### Como fazer:

1. **No Meta for Developers:**
   - Vá em: **WhatsApp** > **Casos de uso** (ícone de lápis)
   - No caso de uso "Conectar-se com clientes pelo WhatsApp", clique em **"Personalizar"**
   - Em **"Início rápido"**, clique em **"Começar a usar a API"**

2. **Siga as duas primeiras etapas:**
   - Etapa 1: Selecione o número de telefone de teste
   - Etapa 2: Envie o modelo `hello_world` para um número da sua escolha
     - Use seu número pessoal (formato: código país + DDD + número)
     - Exemplo: `5511943469442`

3. **Guarde as informações:**
   - **Phone Number ID** (ID do número de telefone de teste)
   - **WABA ID** (ID da conta do WhatsApp Business)

4. **Responda a mensagem:**
   - No seu WhatsApp, você receberá a mensagem `hello_world`
   - **IMPORTANTE:** Responda essa mensagem!
   - Isso mantém a conversa ativa e abre a janela de 24 horas

---

## 🔑 ETAPA 4: Criar Usuário do Sistema e Token Permanente

**Por que é importante:**
- Tokens temporários expiram rapidamente (24 horas)
- Tokens permanentes não expiram
- Necessário para desenvolvimento contínuo

### Como fazer:

1. **Acessar Configurações do Negócio:**
   - No Meta for Developers, vá em: **Configurações do negócio** ou **Business Settings**
   - Ou acesse: https://business.facebook.com/settings

2. **Criar Usuário do Sistema:**
   - Clique em **"Usuários do sistema"** na barra lateral
   - Clique no botão **"Adicionar +"** no canto superior direito
   - Siga as instruções para criar um novo usuário do sistema
   - Dê um nome (ex: "Nexus Retail System User")

3. **Atribuir Ativos:**
   - Selecione o novo usuário do sistema
   - Clique em **"Atribuir ativos"**
   - Selecione seu **app** e ative **"Gerenciar app"** em **"Controle total"**
   - Selecione sua **conta do WhatsApp Business** e ative **"Gerenciar contas do WhatsApp Business"** em **"Controle total"**
   - Clique em **"Atribuir ativos"**

4. **Gerar Token:**
   - Clique em **"Gerar token"**
   - Siga as instruções
   - **Adicione as seguintes permissões:**
     - ✅ `business_management`
     - ✅ `whatsapp_business_messaging`
     - ✅ `whatsapp_business_management`
   - **COPIE O TOKEN** e guarde em local seguro
   - ⚠️ **Este token não expira!** (diferente do temporário)

5. **Atualizar no Banco:**
   - Quando tiver o token permanente, me avise
   - Vou atualizar no banco de dados

---

## 📨 ETAPA 5: Enviar Mensagem Não-Modelo

**Por que é importante:**
- Testa o envio de mensagens reais
- Verifica se webhooks estão funcionando
- Abre janela de 24 horas para receber mensagens

### Como fazer:

1. **Depois de responder a mensagem hello_world:**
   - A janela de atendimento ao cliente de 24 horas está aberta
   - Você pode enviar mensagens não-modelo

2. **Enviar mensagem via API:**
   - Use o exemplo da documentação (ajustado):
   ```bash
   curl 'https://graph.facebook.com/v23.0/<TEST_BUSINESS_PHONE_NUMBER_ID>/messages' \
   -H 'Content-Type: application/json' \
   -H 'Authorization: Bearer <SYSTEM_USER_ACCESS_TOKEN>' \
   -d '{
     "messaging_product": "whatsapp",
     "recipient_type": "individual",
     "to": "<WHATSAPP_USER_PHONE_NUMBER>",
     "type": "text",
     "text": {
       "body": "Hello!"
     }
   }'
   ```

3. **Substitua:**
   - `<TEST_BUSINESS_PHONE_NUMBER_ID>` → Seu Phone Number ID
   - `<SYSTEM_USER_ACCESS_TOKEN>` → Token permanente do usuário do sistema
   - `<WHATSAPP_USER_PHONE_NUMBER>` → Seu número (ex: `5511943469442`)

4. **Verificar webhook:**
   - Após enviar, verifique o ngrok (http://127.0.0.1:4040)
   - Deve aparecer requisição POST
   - Backend deve processar

---

## 🔍 Por que Mensagens Reais Não Chegam?

### Problema Identificado:

Segundo a documentação oficial, para receber mensagens reais:

1. **Você precisa enviar uma mensagem de modelo primeiro** (hello_world)
2. **Você precisa responder essa mensagem** (abre janela de 24h)
3. **Dentro da janela de 24h**, mensagens reais geram webhooks

**Se você não fez isso:**
- Mensagens reais não geram webhooks
- Só mensagens de teste do Meta funcionam

---

## 📋 Checklist Baseado na Documentação:

- [ ] Etapa 1: App criado e configurado ✅ (já feito)
- [ ] Etapa 2: Enviar mensagem hello_world ⚠️ **FAZER AGORA**
- [ ] Etapa 2: Responder mensagem hello_world ⚠️ **FAZER AGORA**
- [ ] Etapa 3: Webhook configurado ✅ (já feito)
- [ ] Etapa 4: Criar usuário do sistema ⚠️ **FAZER AGORA**
- [ ] Etapa 4: Gerar token permanente ⚠️ **FAZER AGORA**
- [ ] Etapa 5: Enviar mensagem não-modelo ⚠️ **DEPOIS**

---

## 🚀 Próximos Passos:

1. **Enviar mensagem hello_world:**
   - Siga a Etapa 2 acima
   - Responda a mensagem no WhatsApp

2. **Criar usuário do sistema:**
   - Siga a Etapa 4 acima
   - Gere token permanente

3. **Me avise quando tiver:**
   - Token permanente do usuário do sistema
   - Vou atualizar no banco

4. **Testar:**
   - Enviar mensagem não-modelo
   - Verificar se webhook funciona

---

**Siga a Etapa 2 primeiro (enviar hello_world e responder), depois a Etapa 4 (criar usuário do sistema). Me avise quando completar!**

