# Como Cadastrar uma Loja no Banco

## Opção 1: Via SQL direto

1. Conecte ao PostgreSQL:
```bash
docker exec -it nexus-postgres psql -U nexususer -d nexusretail
```

2. Execute o INSERT (substitua os valores):
```sql
INSERT INTO stores (name, waba_id, phone_number_id, api_key, status, created_at, updated_at)
VALUES (
    'Minha Loja',
    'SEU_WABA_ID',
    'SEU_PHONE_NUMBER_ID',
    'SEU_ACCESS_TOKEN',
    'ACTIVE',
    NOW(),
    NOW()
);
```

3. Verifique se foi criado:
```sql
SELECT * FROM stores;
```

## Opção 2: Criar API endpoint (futuro)

Vamos criar um endpoint REST para cadastrar lojas via API.

## Onde encontrar os valores:

### Phone Number ID:
- Meta for Developers > Seu App > WhatsApp > Configuração
- Seção "Números de telefone"
- Copie o "ID do número de telefone"

### WABA ID (WhatsApp Business Account ID):
- Meta for Developers > Seu App > WhatsApp > Configuração
- Seção "Conta comercial" ou "Business Account"
- Copie o ID

### Access Token:
- Meta for Developers > Seu App > WhatsApp > Configuração
- Seção "Token de acesso" ou "Access Token"
- Gere um token temporário ou permanente

