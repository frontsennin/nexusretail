# 🔧 Troubleshooting - Nexus Retail

## Problema: Webhook recebe mensagem mas não salva no banco

### Sintomas:
- Webhook recebe o payload corretamente (visto no painel do Meta)
- Mas a mensagem não aparece na tabela `messages` do banco

### Possíveis causas e soluções:

#### 1. Backend não está processando o payload

**Verificar:**
- Olhe os logs do backend quando uma mensagem chega
- Procure por: `"Loja não encontrada para Phone Number ID"`
- Procure por: `"Mensagem recebida salva"`

**Solução:**
- Se aparecer "Loja não encontrada", verifique se o `phone_number_id` no banco está correto
- Compare com o `phone_number_id` que vem no payload do webhook

#### 2. Backend precisa ser reiniciado

**Solução:**
- Pare o backend (Ctrl+C)
- Reinicie: `./mvnw spring-boot:run`
- Envie uma nova mensagem de teste

#### 3. Erro silencioso no processamento

**Verificar logs:**
- Procure por erros no console do backend
- Verifique se há exceções sendo lançadas

**Solução:**
- Aumente o nível de log: `logging.level.com.nexusretail=DEBUG` no `application.properties`
- Reinicie o backend
- Envie uma nova mensagem e veja os logs detalhados

#### 4. Phone Number ID não corresponde

**Verificar:**
```sql
SELECT phone_number_id FROM stores;
```

**Comparar com o payload:**
- No payload do webhook, procure por `metadata.phone_number_id`
- Deve ser exatamente igual ao que está no banco

**Solução:**
- Se for diferente, atualize no banco:
```sql
UPDATE stores SET phone_number_id = 'NOVO_ID_AQUI' WHERE id = 1;
```

---

## Verificar se está funcionando:

### 1. Teste rápido:
```bash
# Verificar loja cadastrada
docker exec -it nexus-postgres psql -U nexususer -d nexusretail -c "SELECT * FROM stores;"

# Verificar mensagens recebidas
docker exec -it nexus-postgres psql -U nexususer -d nexusretail -c "SELECT COUNT(*) FROM messages;"

# Verificar clientes criados
docker exec -it nexus-postgres psql -U nexususer -d nexusretail -c "SELECT COUNT(*) FROM customers;"
```

### 2. Enviar mensagem de teste:
- Envie uma mensagem para o número do WhatsApp Business
- Olhe os logs do backend imediatamente
- Verifique se aparece: `"Mensagem recebida salva"`

### 3. Verificar logs detalhados:
- No terminal do backend, você deve ver:
  - `Webhook recebido - Signature: ...`
  - `Mensagem recebida salva - ID: ..., Cliente: ..., Loja: ...`

---

## Comandos úteis:

### Ver todas as mensagens:
```sql
SELECT m.id, m.body, m.direction, m.status, c.phone, c.name, s.name as store
FROM messages m
JOIN customers c ON m.customer_id = c.id
JOIN stores s ON m.store_id = s.id
ORDER BY m.created_at DESC;
```

### Ver clientes:
```sql
SELECT id, phone, name, store_id FROM customers;
```

### Ver lojas:
```sql
SELECT id, name, phone_number_id, waba_id, status FROM stores;
```

### Limpar dados de teste:
```sql
DELETE FROM messages;
DELETE FROM customers;
-- Não delete stores se quiser manter a configuração!
```

