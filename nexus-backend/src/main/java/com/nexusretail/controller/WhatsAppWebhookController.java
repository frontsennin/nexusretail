package com.nexusretail.controller;

import com.nexusretail.dto.WebhookPayload;
import com.nexusretail.dto.WebhookVerificationRequest;
import com.nexusretail.service.WebhookSecurityService;
import com.nexusretail.service.WebhookProcessingService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

/**
 * Controller responsável por receber e processar os webhooks da Meta WhatsApp Cloud API.
 * 
 * Endpoints:
 * - GET /webhook: Verificação de inscrição (hub.challenge)
 * - POST /webhook: Recebimento de mensagens e status
 */
@RestController
@RequestMapping("/webhook")
@RequiredArgsConstructor
@Slf4j
public class WhatsAppWebhookController {

    private final WebhookSecurityService webhookSecurityService;
    private final WebhookProcessingService webhookProcessingService;

    @Value("${whatsapp.webhook.verify-token}")
    private String verifyToken;

    /**
     * GET /webhook
     * Endpoint de verificação usado pela Meta para validar a inscrição do webhook.
     * 
     * Parâmetros esperados:
     * - hub.mode: deve ser "subscribe"
     * - hub.verify_token: token configurado na aplicação
     * - hub.challenge: string aleatória que deve ser retornada
     */
    @GetMapping
    public ResponseEntity<String> verifyWebhook(
            @RequestParam("hub.mode") String mode,
            @RequestParam("hub.verify_token") String token,
            @RequestParam("hub.challenge") String challenge) {

        log.info("=== VERIFICAÇÃO DE WEBHOOK ===");
        log.info("Mode: {}, Token: {}, Challenge: {}", mode, token, challenge);

        if ("subscribe".equals(mode) && verifyToken.equals(token)) {
            log.info("✅ Webhook verificado com sucesso! Challenge: {}", challenge);
            return ResponseEntity.ok(challenge);
        }

        log.warn("❌ Falha na verificação do webhook - Token inválido ou mode incorreto");
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Verification failed");
    }

    /**
     * POST /webhook
     * Endpoint que recebe os eventos do WhatsApp (mensagens, status, etc).
     * 
     * Valida a assinatura X-Hub-Signature-256 antes de processar.
     */
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<String> handleWebhook(
            @RequestHeader(value = "X-Hub-Signature-256", required = false) String signature,
            HttpServletRequest request) {

        log.info("=== WEBHOOK RECEBIDO ===");
        log.info("Signature: {}", signature != null ? "Presente" : "Ausente");

        try {
            // Lê o payload como bytes para validação de assinatura
            byte[] payloadBytes = request.getInputStream().readAllBytes();
            String payloadString = new String(payloadBytes, StandardCharsets.UTF_8);

            log.info("Payload recebido (primeiros 500 chars): {}", 
                payloadString.length() > 500 ? payloadString.substring(0, 500) + "..." : payloadString);

            // Valida a assinatura de segurança
            if (!webhookSecurityService.validateSignature(signature, payloadBytes)) {
                log.error("❌ Assinatura inválida! Rejeitando webhook.");
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Invalid signature");
            }

            log.info("✅ Assinatura válida. Processando webhook...");

            // Processa o webhook
            webhookProcessingService.processWebhook(payloadString);

            log.info("✅ Webhook processado com sucesso!");

            // Retorna 200 OK para a Meta
            return ResponseEntity.ok("OK");

        } catch (IOException e) {
            log.error("❌ Erro ao ler payload do webhook: ", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Error processing webhook");
        } catch (Exception e) {
            log.error("❌ Erro ao processar webhook: ", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Error processing webhook");
        }
    }
}
