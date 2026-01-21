package com.nexusretail.service;

import lombok.extern.slf4j.Slf4j;
import org.apache.commons.codec.digest.HmacUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;

/**
 * Serviço responsável pela validação de segurança do webhook da Meta.
 * Valida o X-Hub-Signature-256 para garantir que as requisições são autênticas.
 */
@Service
@Slf4j
public class WebhookSecurityService {

    @Value("${whatsapp.webhook.app-secret:}")
    private String appSecret;

    /**
     * Valida a assinatura HMAC SHA-256 do webhook da Meta.
     * 
     * @param signatureHeader Valor do header X-Hub-Signature-256 (formato: sha256=...)
     * @param payload Corpo da requisição em bytes
     * @return true se a assinatura for válida, false caso contrário
     */
    public boolean validateSignature(String signatureHeader, byte[] payload) {
        if (appSecret == null || appSecret.isEmpty()) {
            log.warn("App Secret não configurado. Validação de assinatura desabilitada.");
            return true; // Em desenvolvimento, permite sem validação
        }

        if (signatureHeader == null || !signatureHeader.startsWith("sha256=")) {
            log.error("Assinatura inválida ou ausente: {}", signatureHeader);
            return false;
        }

        try {
            String receivedSignature = signatureHeader.substring(7); // Remove "sha256="
            String calculatedSignature = calculateSignature(payload);

            boolean isValid = receivedSignature.equals(calculatedSignature);
            
            if (!isValid) {
                log.error("Assinatura inválida! Recebida: {}, Calculada: {}", 
                    receivedSignature, calculatedSignature);
            }

            return isValid;
        } catch (Exception e) {
            log.error("Erro ao validar assinatura: ", e);
            return false;
        }
    }

    /**
     * Calcula a assinatura HMAC SHA-256 do payload.
     */
    private String calculateSignature(byte[] payload) throws NoSuchAlgorithmException, InvalidKeyException {
        Mac mac = Mac.getInstance("HmacSHA256");
        SecretKeySpec secretKeySpec = new SecretKeySpec(
            appSecret.getBytes(StandardCharsets.UTF_8), 
            "HmacSHA256"
        );
        mac.init(secretKeySpec);
        byte[] hash = mac.doFinal(payload);
        
        return bytesToHex(hash);
    }

    /**
     * Converte bytes para hexadecimal.
     */
    private String bytesToHex(byte[] bytes) {
        StringBuilder result = new StringBuilder();
        for (byte b : bytes) {
            result.append(String.format("%02x", b));
        }
        return result.toString();
    }
}

