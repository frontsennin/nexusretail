# 📖 Guia Passo a Passo - Nexus Retail

Este guia vai te levar do zero até ter o webhook funcionando e recebendo mensagens do WhatsApp.

---

## 📋 Pré-requisitos

Antes de começar, você precisa ter instalado:

1. **Java 21** - [Download aqui](https://www.oracle.com/java/technologies/downloads/#java21)
2. **Maven** (ou usar o wrapper que já está no projeto)
3. **Docker Desktop** - [Download aqui](https://www.docker.com/products/docker-desktop)
4. **Node.js 18+** (só se for rodar o frontend) - [Download aqui](https://nodejs.org/)
5. **ngrok** - [Download aqui](https://ngrok.com/download) (para expor o webhook localmente)
6. **Conta no Meta for Developers** - [Criar aqui](https://developers.facebook.com/)

---

## 🚀 PASSO 1: Verificar se tudo está instalado

Abra o terminal (PowerShell ou Git Bash) e verifique:

```bash
# Verificar Java
java -version
# Deve mostrar: openjdk version "21" ou similar

# Verificar Maven (opcional, o projeto tem wrapper)
mvn -version

# Verificar Docker
docker --version

# Verificar Node (se for usar frontend)
node --version
```

Se algum comando der erro, instale o que estiver faltando.

---

## 🗄️ PASSO 2: Iniciar o Banco de Dados

O projeto usa PostgreSQL com pgvector. Vamos subir com Docker:

```bash
# Entre na pasta de infraestrutura
cd nexus-infra

# Inicie os containers
docker-compose up -d

# Verifique se está rodando
docker ps
```

Você deve ver dois containers:
- `nexus-postgres` (porta 5432)
- `nexus-redis` (porta 6379)

**Se der erro:** Certifique-se de que o Docker Desktop está rodando.

---

## ⚙️ PASSO 3: Configurar o Backend

### 3.1. Voltar para a raiz do projeto

```bash
cd ..
```

### 3.2. Configurar variáveis de ambiente (Opcional)

O projeto já tem valores padrão, mas você pode personalizar.

**No Windows (PowerShell):**
```powershell
$env:WHATSAPP_VERIFY_TOKEN="meu_token_secreto_123"
$env:WHATSAPP_APP_SECRET="seu_app_secret_da_meta"
```

**No Windows (Git Bash):**
```bash
export WHATSAPP_VERIFY_TOKEN="meu_token_secreto_123"
export WHATSAPP_APP_SECRET="seu_app_secret_da_meta"
```

**Ou crie um arquivo `.env` na pasta `nexus-backend`** (não é necessário agora, os valores padrão funcionam).

### 3.3. Compilar e rodar o backend

```bash
cd nexus-backend

# Dar permissão de execução ao Maven Wrapper (só na primeira vez, no Git Bash)
chmod +x mvnw

# Compilar o projeto
./mvnw clean install

# Rodar o servidor
./mvnw spring-boot:run
```

**O que esperar:**
- Você verá logs do Spring Boot iniciando
- No final, deve aparecer: `Started NexusRetailApplication in X seconds`
- O servidor estará rodando em `http://localhost:8080`

**Se der erro:**
- Verifique se o PostgreSQL está rodando (`docker ps`)
- Verifique se a porta 8080 não está ocupada
- Veja os logs de erro no terminal

**Deixe este terminal aberto!** O servidor precisa ficar rodando.

---

## 🌐 PASSO 4: Expor o Webhook com ngrok

O Meta precisa acessar seu webhook pela internet. Como você está rodando localmente, vamos usar o ngrok.

### 4.1. Instalar ngrok

Se ainda não instalou:
- Baixe em: https://ngrok.com/download
- Extraia o arquivo
- Adicione ao PATH ou coloque na pasta do projeto

### 4.2. Abrir um NOVO terminal

**Importante:** Deixe o terminal do backend rodando e abra outro terminal.

```bash
# Navegue até onde está o ngrok.exe (ou use o caminho completo)
ngrok http 8080
```

**O que esperar:**
- O ngrok vai mostrar uma interface com uma URL HTTPS
- Algo como: `https://abc123-def456.ngrok-free.app`
- **COPIE ESSA URL!** Você vai precisar dela.

**Exemplo de saída:**
```
Forwarding   https://abc123.ngrok-free.app -> http://localhost:8080
```

**Deixe este terminal aberto também!** O ngrok precisa ficar rodando.

---

## 🔐 PASSO 5: Configurar no Meta for Developers

Agora vamos conectar seu webhook com a Meta.

### 5.1. Acessar o Meta for Developers

1. Acesse: https://developers.facebook.com/
2. Faça login com sua conta do Facebook
3. Vá em **"Meus Apps"** (My Apps) no canto superior direito
4. Selecione seu app (ou crie um novo se não tiver)

### 5.2. Configurar WhatsApp

1. No menu lateral, vá em **"WhatsApp"**
2. Clique em **"Configuração"** (Configuration)
3. Role até a seção **"Webhook"**

### 5.3. Configurar o Webhook

1. Clique em **"Editar"** (Edit) ao lado de "Webhook"
2. Preencha os campos:

   **Callback URL:**
   ```
   https://sua-url-do-ngrok.ngrok-free.app/webhook
   ```
   (Use a URL que você copiou do ngrok)

   **Verify Token:**
   ```
   nexus_retail_verify_token_2024
   ```
   (Este é o valor padrão configurado no projeto)

3. Clique em **"Verificar e salvar"** (Verify and Save)

**O que deve acontecer:**
- Se tudo estiver certo, aparecerá uma mensagem de sucesso
- O backend no seu terminal vai mostrar um log de verificação

**Se der erro:**
- Verifique se o backend está rodando
- Verifique se o ngrok está rodando
- Verifique se a URL está correta (com `/webhook` no final)
- Verifique se o token está correto

### 5.4. Selecionar eventos do Webhook

1. Ainda na página de Configuração do WhatsApp
2. Role até **"Campos do Webhook"** (Webhook fields)
3. Marque as opções:
   - ✅ **messages** (mensagens)
   - ✅ **message_status** (status das mensagens)
4. Clique em **"Salvar"**

---

## ✅ PASSO 6: Testar o Webhook

Agora vamos verificar se está tudo funcionando!

### 6.1. Verificar se o webhook está ativo

No painel do Meta for Developers:
- Você deve ver um status verde ao lado do webhook
- Deve mostrar "Webhook ativo" ou similar

### 6.2. Enviar uma mensagem de teste

1. Pegue o número do WhatsApp Business que você configurou
2. Envie uma mensagem de teste para esse número
3. **Olhe o terminal do backend!**

**O que você deve ver:**
```
Webhook recebido - Signature: sha256=...
Payload: {...}
Mensagem recebida salva - ID: wamid.xxx, Cliente: 5511999999999, Loja: ...
```

**Se aparecer isso, está funcionando! 🎉**

### 6.3. Verificar no banco de dados (Opcional)

Você pode verificar se as mensagens estão sendo salvas:

```bash
# Conectar ao PostgreSQL
docker exec -it nexus-postgres psql -U nexususer -d nexusretail

# Ver mensagens
SELECT * FROM messages;

# Ver clientes
SELECT * FROM customers;

# Ver lojas
SELECT * FROM stores;

# Sair
\q
```

---

## 🎨 PASSO 7: Rodar o Frontend (Opcional)

Se quiser ver o dashboard:

### 7.1. Instalar dependências

```bash
cd nexus-frontend
npm install
```

### 7.2. Rodar o servidor de desenvolvimento

```bash
npm start
# ou
ng serve
```

### 7.3. Acessar o dashboard

Abra o navegador em: `http://localhost:4200`

Você verá o dashboard inicial com cards de métricas.

---

## 🐛 Resolução de Problemas

### Erro: "Porta 8080 já em uso"

**Solução:**
```bash
# Windows - Ver o que está usando a porta
netstat -ano | findstr :8080

# Matar o processo (substitua PID pelo número que aparecer)
taskkill /PID <PID> /F
```

### Erro: "PostgreSQL connection refused"

**Solução:**
```bash
# Verificar se o Docker está rodando
docker ps

# Se não estiver, iniciar
cd nexus-infra
docker-compose up -d
```

### Erro: "Webhook verification failed"

**Solução:**
- Verifique se o token está correto (deve ser: `nexus_retail_verify_token_2024`)
- Verifique se o backend está rodando
- Verifique se a URL do ngrok está correta

### Erro: "Assinatura inválida"

**Solução:**
- Configure o `WHATSAPP_APP_SECRET` no backend
- O App Secret você encontra no Meta for Developers > Configurações > Básico

---

## 📝 Checklist Final

Marque conforme for completando:

- [ ] Java 21 instalado
- [ ] Docker rodando
- [ ] PostgreSQL iniciado (`docker ps`)
- [ ] Backend compilado e rodando
- [ ] ngrok rodando e URL copiada
- [ ] Webhook configurado no Meta
- [ ] Webhook verificado com sucesso
- [ ] Mensagem de teste enviada
- [ ] Logs aparecendo no backend
- [ ] Frontend rodando (opcional)

---

## 🎯 Próximos Passos

Agora que o webhook está funcionando:

1. **Criar uma loja no banco** (via SQL ou API futura)
2. **Implementar processamento de IA** (Gemini/OpenAI)
3. **Criar dashboard completo** com métricas reais
4. **Adicionar upload de catálogo de produtos**

---

## 💡 Dicas

- **Sempre deixe o backend e ngrok rodando** enquanto testar
- **Use o terminal do backend** para ver os logs em tempo real
- **O ngrok tem limite de conexões gratuitas**, considere upgrade se necessário
- **Guarde o App Secret em segurança**, não commite no Git!

---

**Pronto! Agora você tem o Nexus Retail funcionando e recebendo mensagens do WhatsApp! 🚀**

Se tiver alguma dúvida em algum passo, me avise!

