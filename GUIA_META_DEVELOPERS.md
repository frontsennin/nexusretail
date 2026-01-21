# 📖 Guia Detalhado - Meta for Developers

Este guia mostra **exatamente** onde encontrar cada informação necessária no painel do Meta.

---

## 🎯 O que você precisa encontrar:

1. **Phone Number ID** - ID do número de telefone
2. **WABA ID** - ID da conta comercial do WhatsApp Business
3. **Access Token** - Token de acesso da API

---

## 📱 PASSO 1: Encontrar o Phone Number ID

Você já está na página certa! Na tela que você mostrou:

### O que você vê na tabela:
- **Número de telefone**: `15551699079` (com ícone do WhatsApp)
- **Nome**: "Test Number"
- **Status**: "Não verificado"

### ⚠️ IMPORTANTE:
O número `15551699079` **NÃO é o Phone Number ID**. O Phone Number ID é um número diferente!

### Como encontrar o Phone Number ID correto:

1. **Na mesma página que você está** (Telefones/Números de telefone):
   - Clique no **ícone de engrenagem (⚙️)** que está no final da linha do número `15551699079`
   - OU clique diretamente no **número** `15551699079`

2. Isso vai abrir os **detalhes do número**

3. Procure por uma seção que mostra:
   - **"ID do número de telefone"** ou **"Phone number ID"**
   - Geralmente é um número longo, tipo: `123456789012345` ou similar

4. **Copie esse ID** - esse é o `phone_number_id` que você precisa!

---

## 🏢 PASSO 2: Encontrar o WABA ID (WhatsApp Business Account ID)

### Onde procurar:

1. **No topo direito da página** que você está, tem um dropdown que mostra:
   - **"Test WhatsApp Business Account"** (ou o nome da sua conta)

2. **Clique nesse dropdown**

3. Procure por:
   - **"Configurações da conta"** ou **"Account settings"**
   - **"Informações da conta"** ou **"Account info"**
   - **"ID da conta comercial"** ou **"Business Account ID"**

4. O WABA ID geralmente aparece como:
   - Um número longo tipo: `123456789012345`
   - Ou pode estar em uma URL como: `https://business.facebook.com/wa/manage/account/?business_id=123456789012345`

### Alternativa - Via URL:

1. Na mesma página, olhe a URL do navegador
2. Procure por algo como: `business_id=123456789012345`
3. Esse número é o WABA ID

---

## 🔑 PASSO 3: Encontrar o Access Token

### Onde procurar:

1. **Volte para a página principal do seu app**:
   - No menu lateral esquerdo, clique em **"WhatsApp"**
   - Depois clique em **"Configuração"** (Configuration)

2. **Na página de Configuração**, procure por uma seção chamada:
   - **"Token de acesso"** ou **"Access Token"**
   - **"API Token"**
   - **"Temporary access token"** ou **"Permanent access token"**

3. **Se não encontrar um token pronto**:
   - Procure por um botão **"Gerar token"** ou **"Generate token"**
   - Clique nele
   - Copie o token gerado

### ⚠️ IMPORTANTE sobre tokens:
- **Temporary tokens** expiram em algumas horas
- **Permanent tokens** não expiram, mas precisam de permissões específicas
- Para desenvolvimento, um temporary token já serve

---

## 📋 PASSO 4: Resumir os dados encontrados

Depois de encontrar tudo, você terá algo assim:

```
Phone Number ID: 123456789012345
WABA ID: 987654321098765
Access Token: EAAxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
```

---

## 💾 PASSO 5: Inserir no banco de dados

Agora vamos cadastrar a loja no banco:

### 1. Abrir o terminal e conectar ao PostgreSQL:

```bash
docker exec -it nexus-postgres psql -U nexususer -d nexusretail
```

### 2. Executar o INSERT (substitua pelos valores que você encontrou):

```sql
INSERT INTO stores (name, waba_id, phone_number_id, api_key, status, created_at, updated_at)
VALUES (
    'Minha Loja Teste',                    -- Nome qualquer
    '987654321098765',                     -- WABA ID que você encontrou
    '123456789012345',                     -- Phone Number ID que você encontrou
    'EAAxxxxxxxxxxxxxxxxxxxxxxxxxxxxx',    -- Access Token que você encontrou
    'ACTIVE',
    NOW(),
    NOW()
);
```

### 3. Verificar se foi criado:

```sql
SELECT id, name, phone_number_id, status FROM stores;
```

### 4. Sair do PostgreSQL:

```sql
\q
```

---

## ✅ Checklist Final

- [ ] Phone Number ID encontrado e copiado
- [ ] WABA ID encontrado e copiado
- [ ] Access Token encontrado/gerado e copiado
- [ ] Loja cadastrada no banco de dados
- [ ] Campos do webhook selecionados (`messages` e `message_status`)
- [ ] Pronto para testar!

---

## 🆘 Se não encontrar alguma informação:

### Phone Number ID não aparece?
- Tente clicar no número diretamente
- Ou vá em: WhatsApp > Configuração > Números de telefone
- Procure por "Detalhes" ou "Details" do número

### WABA ID não aparece?
- Tente acessar: https://business.facebook.com/wa/manage/account/
- Ou procure no menu: Configurações > Informações da conta

### Access Token não aparece?
- Vá em: WhatsApp > Configuração
- Procure por "API" ou "Tokens"
- Se não tiver, pode ser que precise gerar um novo

---

**Me avise quando encontrar os 3 valores e eu te ajudo a inserir no banco!** 🚀

