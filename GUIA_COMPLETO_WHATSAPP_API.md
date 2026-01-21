# 📱 Guia Completo: Configuração WhatsApp API do Zero

Este guia vai te levar do zero até ter o webhook funcionando e recebendo mensagens reais.

---

## 📋 PRÉ-REQUISITOS

Antes de começar, você precisa ter:

- [ ] Conta no Meta for Developers (Facebook)
- [ ] Aplicativo criado no Meta for Developers
- [ ] Número de telefone real para verificar (pode ser seu número pessoal)
- [ ] Java 21 instalado
- [ ] Docker Desktop instalado e rodando
- [ ] ngrok instalado
- [ ] Acesso ao terminal (Git Bash ou PowerShell)

---

## 🚀 FASE 1: Configuração no Meta for Developers

### PASSO 1.1: Acessar o Meta for Developers

1. Acesse: **https://developers.facebook.com/**
2. Faça login com sua conta do Facebook
3. Se não tiver conta, crie uma

### PASSO 1.2: Criar ou Selecionar App

1. No canto superior direito, clique em **"Meus Apps"** ou **"My Apps"**
2. Se já tiver um app:
   - Clique no app desejado (ex: "nexusretail")
3. Se não tiver app:
   - Clique em **"Criar App"** ou **"Create App"**
   - Escolha **"Negócios"** ou **"Business"**
   - Preencha nome do app e email de contato
   - Clique em **"Criar App"**

### PASSO 1.3: Adicionar Produto WhatsApp

1. No menu lateral esquerdo, procure por **"WhatsApp"**
2. Se não aparecer:
   - Clique em **"Adicionar produto"** ou **"Add Product"**
   - Procure por **"WhatsApp"**
   - Clique em **"Configurar"** ou **"Set Up"**

### PASSO 1.4: Verificar Número de Telefone

1. Vá em: **WhatsApp** > **Gerenciador do WhatsApp** > **Telefones**
2. Se já tiver um número:
   - Anote o número
   - Clique no número para ver detalhes
3. Se não tiver número:
   - Clique em **"Adicionar número de telefone"** ou **"Add phone number"**
   - Digite seu número (formato: código do país + DDD + número)
     - Exemplo: `5511943469442` (55 = Brasil, 11 = DDD, 943469442 = número)
   - Clique em **"Avançar"** ou **"Next"**
   - Escolha método de verificação: **SMS** ou **Ligação**
   - Digite o código recebido
   - Clique em **"Verificar"**

### PASSO 1.5: Obter Phone Number ID

1. Ainda em **Telefones**, clique no número verificado
2. Procure por **"ID do número de telefone"** ou **"Phone number ID"**
3. **COPIE ESSE ID** - você vai precisar dele
   - Exemplo: `983500191513743`
4. Anote também o número de telefone (ex: `15551699079`)

### PASSO 1.6: Obter WABA ID (WhatsApp Business Account ID)

1. No topo direito da página, há um dropdown com o nome da conta
   - Exemplo: "Test WhatsApp Business Account"
2. Clique nesse dropdown
3. Procure por:
   - **"ID da conta comercial"** ou **"Business Account ID"**
   - **"Identificação"** ou **"ID"**
4. **COPIE ESSE ID** - você vai precisar dele
   - Exemplo: `2924018877792357`
5. Ou procure na URL quando estiver na página de configuração

### PASSO 1.7: Gerar Access Token

1. Vá em: **WhatsApp** > **Configuração** ou **Configuration**
2. Procure por **"Token de acesso temporário"** ou **"Temporary Access Token"**
3. Se não aparecer:
   - Procure por **"API"** ou **"Tokens"**
   - Ou **"Gerar token"** ou **"Generate token"**
4. Clique em **"Gerar token"** ou **"Generate token"**
5. **COPIE O TOKEN GERADO** - você vai precisar dele
   - Exemplo: `EAARkHs9tOBgBQ...` (token longo)
6. ⚠️ **IMPORTANTE:** Tokens temporários expiram em 24 horas
   - Para produção, você precisará gerar um token permanente

---

## 🗄️ FASE 2: Configurar Banco de Dados

### PASSO 2.1: Iniciar PostgreSQL

1. Abra o terminal
2. Execute:
   ```bash
   cd nexus-infra
   docker-compose up -d
   ```
3. Aguarde alguns segundos
4. Verifique se está rodando:
   ```bash
   docker ps
   ```
5. Você deve ver dois containers:
   - `nexus-postgres` (porta 5432)
   - `nexus-redis` (porta 6379)

### PASSO 2.2: Cadastrar Loja no Banco

1. Execute:
   ```bash
   docker exec -it nexus-postgres psql -U nexususer -d nexusretail
   ```

2. Execute o INSERT (substitua pelos valores que você copiou):
   ```sql
   INSERT INTO stores (name, waba_id, phone_number_id, api_key, status, created_at, updated_at)
   VALUES (
       'Minha Loja',
       'SEU_WABA_ID_AQUI',           -- Cole o WABA ID aqui
       'SEU_PHONE_NUMBER_ID_AQUI',   -- Cole o Phone Number ID aqui
       'SEU_ACCESS_TOKEN_AQUI',       -- Cole o Access Token aqui
       'ACTIVE',
       NOW(),
       NOW()
   );
   ```

3. Verifique se foi criado:
   ```sql
   SELECT id, name, phone_number_id, waba_id, status FROM stores;
   ```

4. Você deve ver sua loja listada

5. Saia do PostgreSQL:
   ```sql
   \q
   ```

---

## 🔧 FASE 3: Configurar Backend

### PASSO 3.1: Verificar Configuração

1. Abra o arquivo: `nexus-backend/src/main/resources/application.properties`
2. Verifique se está assim:
   ```properties
   server.port=8080
   spring.datasource.url=jdbc:postgresql://localhost:5432/nexusretail
   spring.datasource.username=nexususer
   spring.datasource.password=nexuspass
   whatsapp.webhook.verify-token=nexus_retail_verify_token_2024
   ```

### PASSO 3.2: Iniciar Backend

1. Abra um terminal
2. Execute:
   ```bash
   cd nexus-backend
   ./mvnw spring-boot:run
   ```

3. Aguarde o backend iniciar
4. Você deve ver no final:
   ```
   Started NexusRetailApplication in X seconds
   ```

5. **DEIXE ESTE TERMINAL ABERTO** - o backend precisa ficar rodando

6. ⚠️ **IMPORTANTE:** Se der erro de conexão com banco:
   - Verifique se o PostgreSQL está rodando (`docker ps`)
   - Verifique se as credenciais estão corretas

---

## 🌐 FASE 4: Configurar ngrok

### PASSO 4.1: Iniciar ngrok

1. **Abra um NOVO terminal** (deixe o backend rodando)
2. Execute:
   ```bash
   ngrok http 8080
   ```

3. Você verá algo como:
   ```
   Forwarding   https://xxxxx.ngrok-free.app -> http://localhost:8080
   ```

4. **COPIE A URL HTTPS** - você vai precisar dela
   - Exemplo: `https://shakiest-lowell-semisentimentally.ngrok-free.dev`

5. **DEIXE ESTE TERMINAL ABERTO** - o ngrok precisa ficar rodando

6. ⚠️ **IMPORTANTE:** 
   - Se fechar o ngrok, a URL muda
   - Você precisará atualizar no Meta

---

## 🔐 FASE 5: Configurar Webhook no Meta

### PASSO 5.1: Acessar Configuração do Webhook

1. Acesse: **https://developers.facebook.com/**
2. Vá em: **Meus Apps** > Seu App > **WhatsApp** > **Configuração**
3. Role até a seção **"Assinar os webhooks"** ou **"Subscribe to webhooks"**

### PASSO 5.2: Configurar URL de Callback

1. Clique em **"Editar"** ou **"Edit"** ao lado de "Webhook"
2. No campo **"URL de callback"** ou **"Callback URL"**, cole:
   ```
   https://SUA-URL-DO-NGROK.ngrok-free.dev/webhook
   ```
   - Substitua `SUA-URL-DO-NGROK` pela URL que você copiou do ngrok
   - **IMPORTANTE:** Deve terminar com `/webhook`
   - Exemplo: `https://shakiest-lowell-semisentimentally.ngrok-free.dev/webhook`

### PASSO 5.3: Configurar Verify Token

1. No campo **"Verificar token"** ou **"Verify token"**, digite:
   ```
   nexus_retail_verify_token_2024
   ```
   - Este é o token configurado no `application.properties`
   - Deve ser exatamente igual

### PASSO 5.4: Verificar e Salvar

1. Clique em **"Verificar e salvar"** ou **"Verify and save"**
2. **O que deve acontecer:**
   - O Meta fará uma requisição GET para seu webhook
   - O backend deve retornar o `hub.challenge`
   - Deve aparecer mensagem de sucesso: "Webhook verificado com sucesso"
3. **No terminal do backend**, você deve ver:
   ```
   === VERIFICAÇÃO DE WEBHOOK ===
   ✅ Webhook verificado com sucesso! Challenge: [número]
   ```

4. ⚠️ **Se der erro:**
   - Verifique se o backend está rodando
   - Verifique se o ngrok está rodando
   - Verifique se a URL está correta (com `/webhook` no final)
   - Verifique se o token está correto

### PASSO 5.5: Selecionar Campos do Webhook

1. Ainda na página de Configuração, procure por **"Campos do webhook"** ou **"Webhook Fields"**
2. Você verá uma tabela com vários campos
3. **Marque os seguintes campos:**
   - ✅ **messages** - Para receber mensagens
   - ✅ **message_status** - Para receber status de entrega/leitura
4. Clique em **"Salvar"** ou **"Save"**

### PASSO 5.6: Verificar Status

1. Verifique se o webhook está **"Ativo"** ou **"Active"**
2. Deve aparecer um indicador verde ou status positivo
3. Se aparecer erro, verifique os passos anteriores

---

## 🧪 FASE 6: Testar

### PASSO 6.1: Preparar para Teste

1. **Deixe abertos:**
   - Terminal do backend (rodando)
   - Terminal do ngrok (rodando)
   - Interface do ngrok no navegador: **http://127.0.0.1:4040**

### PASSO 6.2: Enviar Mensagem de Teste

1. Pegue seu WhatsApp pessoal
2. Envie uma mensagem para o número verificado
   - Exemplo: Se seu número é `15551699079`, envie para `+1 555 169 9079`
3. **IMEDIATAMENTE** verifique:

### PASSO 6.3: Verificar ngrok

1. Abra: **http://127.0.0.1:4040**
2. Clique em **"Requests"** ou **"Requisições"**
3. **Você deve ver:**
   - Uma nova requisição POST para `/webhook`
   - Status 200 OK
   - Timestamp recente

### PASSO 6.4: Verificar Backend

1. Olhe o terminal do backend
2. **Você deve ver:**
   ```
   === WEBHOOK RECEBIDO ===
   Signature: Presente
   Payload recebido (primeiros 500 chars): {...}
   ✅ Assinatura válida. Processando webhook...
   Mensagem recebida salva - ID: wamid.xxx, Cliente: 5511943469442, Loja: Minha Loja
   ✅ Webhook processado com sucesso!
   ```

### PASSO 6.5: Verificar Banco de Dados

1. Execute:
   ```bash
   docker exec -it nexus-postgres psql -U nexususer -d nexusretail -c "SELECT m.id, m.body, m.direction, c.phone, c.name, s.name as store FROM messages m JOIN customers c ON m.customer_id = c.id JOIN stores s ON m.store_id = s.id ORDER BY m.created_at DESC LIMIT 1;"
   ```

2. **Você deve ver:**
   - A mensagem que você enviou
   - O número do cliente
   - O nome da loja

---

## ✅ Checklist Final

Marque conforme for completando:

### Configuração Meta:
- [ ] App criado no Meta for Developers
- [ ] Produto WhatsApp adicionado
- [ ] Número de telefone verificado
- [ ] Phone Number ID copiado
- [ ] WABA ID copiado
- [ ] Access Token gerado e copiado

### Configuração Banco:
- [ ] PostgreSQL rodando (docker ps)
- [ ] Loja cadastrada no banco
- [ ] Dados verificados (SELECT * FROM stores)

### Configuração Backend:
- [ ] Backend rodando na porta 8080
- [ ] Logs mostram "Started NexusRetailApplication"
- [ ] Nenhum erro de conexão com banco

### Configuração ngrok:
- [ ] ngrok rodando
- [ ] URL HTTPS copiada
- [ ] URL termina com porta 8080

### Configuração Webhook:
- [ ] URL de callback configurada no Meta
- [ ] Verify token configurado
- [ ] Webhook verificado com sucesso
- [ ] Campos `messages` e `message_status` marcados
- [ ] Status do webhook mostra "Ativo"

### Teste:
- [ ] Mensagem enviada do WhatsApp
- [ ] Requisição apareceu no ngrok
- [ ] Log apareceu no backend
- [ ] Mensagem salva no banco de dados

---

## 🆘 Problemas Comuns

### Problema: "Webhook não verificado"
**Solução:**
- Verifique se backend está rodando
- Verifique se ngrok está rodando
- Verifique se URL está correta (com `/webhook`)
- Verifique se token está correto

### Problema: "Loja não encontrada"
**Solução:**
- Verifique se Phone Number ID no banco está correto
- Compare com o que vem no payload do webhook
- Execute: `SELECT phone_number_id FROM stores;`

### Problema: "Mensagem não salva"
**Solução:**
- Verifique logs do backend para erros
- Verifique se o banco está acessível
- Verifique se há erros de conexão

### Problema: "ngrok URL mudou"
**Solução:**
- Se fechar o ngrok, a URL muda
- Atualize a URL no Meta
- Verifique e salve novamente

---

## 📝 Resumo dos Dados Necessários

Anote estes dados antes de começar:

1. **Phone Number ID:** `_________________`
2. **WABA ID:** `_________________`
3. **Access Token:** `_________________`
4. **Número de Telefone:** `_________________`
5. **URL do ngrok:** `_________________`

---

**Siga este guia passo a passo e me avise quando chegar em cada fase!**

