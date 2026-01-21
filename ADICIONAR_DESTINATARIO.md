# 📱 Como Adicionar Número de Destinatário

## 🎯 Objetivo:
Adicionar seu número como destinatário para poder receber mensagens de teste.

---

## 📋 Passo a Passo:

### PASSO 1: Localizar o Campo

Na tela de "Testes de API", procure o **passo 3**:
- **"Adicione um número de telefone de destinatário"**
- Ou **"Add a recipient phone number"**

### PASSO 2: Formato do Número

O número deve estar no formato:
- **Código do país + DDD + Número**
- **Sem espaços, parênteses ou hífens**

**Exemplos:**
- ✅ Correto: `5511943469442`
- ❌ Errado: `+55 11 94346-9442`
- ❌ Errado: `(11) 94346-9442`
- ❌ Errado: `55 11 943469442`

### PASSO 3: Adicionar o Número

1. No campo do **passo 3**, digite: `5511943469442`
2. Clique em **"Adicionar"** ou **"Add"**
3. O número deve aparecer na lista abaixo

### PASSO 4: Verificar

Depois de adicionar:
- O número deve aparecer no dropdown do passo 3
- O botão "Enviar mensagem" deve ficar habilitado
- O campo `"to"` no cURL será preenchido automaticamente

---

## ⚠️ Se o Número Já Estiver Adicionado:

Se você já adicionou antes:
- O número deve aparecer no dropdown
- Selecione-o no dropdown
- O botão deve habilitar

---

## ✅ Depois de Adicionar:

1. **Token atualizado** ✅ (já fizemos)
2. **Número adicionado** ⏳ (faça agora)
3. **Botão habilitado** → Pode enviar mensagem
4. **Enviar mensagem** → Recebe no WhatsApp
5. **Responder mensagem** → Abre janela de 24h

---

**Adicione o número `5511943469442` no passo 3 e me diga se o botão habilitou!**

