# 🔍 Troubleshooting: Não Recebe Mensagem no WhatsApp

## ❌ Problema:
Você clica em "Enviar mensagem" mas não recebe a mensagem no WhatsApp.

---

## 🔍 Possíveis Causas:

### 1. Número Não Está Adicionado como Destinatário

**Verificar:**
- No passo 3, seu número está na lista?
- O dropdown mostra seu número selecionado?
- O campo `"to"` no cURL está preenchido?

**Solução:**
- Adicione o número novamente no passo 3
- Formato: `5511943469442` (sem espaços)

### 2. Token Expirado ou Inválido

**Verificar:**
- O token foi gerado há menos de 60 minutos?
- O token está correto no comando cURL?

**Solução:**
- Gere um novo token no passo 1
- Copie o token completo
- Atualize no banco se necessário

### 3. Número Incorreto

**Verificar:**
- O número está no formato correto?
- É o número que você realmente usa no WhatsApp?

**Formato correto:**
- `5511943469442` (código país + DDD + número)
- Sem espaços, parênteses ou hífens

### 4. Número Não Está no WhatsApp

**Verificar:**
- O número `5511943469442` é o número que você usa no WhatsApp?
- Você consegue receber mensagens normais nesse número?

**Solução:**
- Use o número exato que está no seu WhatsApp
- Verifique se o número está ativo

### 5. Erro na API

**Verificar:**
- Quando você clica em "Enviar mensagem", aparece algum erro?
- O botão fica desabilitado?
- Aparece alguma mensagem de erro?

**Solução:**
- Olhe a resposta do cURL (se executar manualmente)
- Verifique se há mensagens de erro na página

---

## 🧪 Teste Passo a Passo:

### Teste 1: Verificar Número Adicionado

1. No passo 3, verifique:
   - Seu número está na lista?
   - Está selecionado no dropdown?

2. Se não estiver:
   - Adicione: `5511943469442`
   - Clique em "Adicionar"

### Teste 2: Verificar Token

1. No passo 1, verifique:
   - Há um token gerado?
   - Foi gerado há menos de 60 minutos?

2. Se não tiver ou expirou:
   - Clique em "Gerar token de acesso"
   - Copie o token

### Teste 3: Verificar Comando cURL

1. No passo 6, olhe o comando cURL
2. Verifique:
   - O campo `"to"` está preenchido? (deve ter seu número)
   - O token está no header `Authorization`?
   - A URL está correta?

### Teste 4: Executar Manualmente

1. Copie o comando cURL completo do passo 6
2. Cole no terminal
3. Execute
4. Veja a resposta:
   - **Se retornar 200 OK:** Mensagem foi enviada
   - **Se retornar erro:** Veja qual é o erro

### Teste 5: Verificar WhatsApp

1. Verifique se o número está correto
2. Verifique se o WhatsApp está conectado
3. Verifique se há notificações desativadas

---

## 🔧 Soluções:

### Solução 1: Adicionar Número Novamente

1. No passo 3, remova o número (se estiver)
2. Adicione novamente: `5511943469442`
3. Certifique-se de que está selecionado
4. Tente enviar novamente

### Solução 2: Gerar Novo Token

1. No passo 1, clique em "Gerar token de acesso"
2. Copie o novo token
3. Me avise para atualizar no banco
4. Tente enviar novamente

### Solução 3: Executar cURL Manualmente

1. Copie o comando cURL do passo 6
2. Substitua `<YOUR_ACCESS_TOKEN>` pelo token
3. Execute no terminal
4. Veja a resposta

### Solução 4: Verificar Número do WhatsApp

1. Confirme qual é o número exato do seu WhatsApp
2. Use esse número (formato: código país + DDD + número)
3. Adicione no passo 3

---

## 📋 Checklist:

- [ ] Número adicionado no passo 3
- [ ] Número selecionado no dropdown
- [ ] Token gerado e válido (menos de 60 min)
- [ ] Campo `"to"` preenchido no cURL
- [ ] Botão "Enviar mensagem" habilitado
- [ ] Número está correto (formato: 5511943469442)
- [ ] WhatsApp está conectado
- [ ] Não há erros na página

---

**Me diga:**
1. O número está adicionado e selecionado no passo 3?
2. Quando você clica em "Enviar mensagem", aparece algum erro?
3. O campo `"to"` no cURL está preenchido com seu número?
4. Qual é o número exato do seu WhatsApp?

Com essas informações, identifico o problema!

