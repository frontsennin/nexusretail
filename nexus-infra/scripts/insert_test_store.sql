-- Script para inserir uma loja de teste
-- IMPORTANTE: Substitua os valores abaixo pelos dados reais do seu WhatsApp Business

INSERT INTO stores (name, waba_id, phone_number_id, api_key, status, created_at, updated_at)
VALUES (
    'Loja Teste',                                    -- Nome da loja
    'SEU_WABA_ID_AQUI',                              -- WhatsApp Business Account ID
    'SEU_PHONE_NUMBER_ID_AQUI',                      -- Phone Number ID (encontre no Meta for Developers)
    'SEU_ACCESS_TOKEN_AQUI',                         -- Access Token da Meta
    'ACTIVE',                                        -- Status
    NOW(),                                           -- Created at
    NOW()                                            -- Updated at
);

-- Para encontrar o Phone Number ID:
-- 1. Vá em Meta for Developers > Seu App > WhatsApp > Configuração
-- 2. Role até "Números de telefone" ou "Phone numbers"
-- 3. Copie o "ID do número de telefone" ou "Phone number ID"

-- Para encontrar o WABA ID:
-- 1. Vá em Meta for Developers > Seu App > WhatsApp > Configuração
-- 2. Procure por "ID da conta comercial" ou "Business Account ID"

