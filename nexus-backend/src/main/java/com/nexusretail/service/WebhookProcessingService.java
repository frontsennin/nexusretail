package com.nexusretail.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.nexusretail.dto.WebhookPayload;
import com.nexusretail.entity.Customer;
import com.nexusretail.entity.Message;
import com.nexusretail.entity.Store;
import com.nexusretail.repository.CustomerRepository;
import com.nexusretail.repository.MessageRepository;
import com.nexusretail.repository.StoreRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Optional;

/**
 * Serviço responsável por processar os eventos recebidos do webhook da Meta.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class WebhookProcessingService {

    private final ObjectMapper objectMapper;
    private final StoreRepository storeRepository;
    private final CustomerRepository customerRepository;
    private final MessageRepository messageRepository;

    @Transactional
    public void processWebhook(String payloadJson) {
        try {
            WebhookPayload payload = objectMapper.readValue(payloadJson, WebhookPayload.class);

            if (!"whatsapp_business_account".equals(payload.getObject())) {
                log.warn("Objeto desconhecido no webhook: {}", payload.getObject());
                return;
            }

            if (payload.getEntry() == null || payload.getEntry().isEmpty()) {
                log.warn("Webhook sem entries");
                return;
            }

            // Processa cada entry
            for (WebhookPayload.Entry entry : payload.getEntry()) {
                processEntry(entry);
            }

        } catch (Exception e) {
            log.error("Erro ao processar webhook: ", e);
            throw new RuntimeException("Falha ao processar webhook", e);
        }
    }

    private void processEntry(WebhookPayload.Entry entry) {
        if (entry.getChanges() == null || entry.getChanges().isEmpty()) {
            return;
        }

        for (WebhookPayload.Entry.Change change : entry.getChanges()) {
            if (!"messages".equals(change.getField())) {
                log.debug("Campo ignorado: {}", change.getField());
                continue;
            }

            WebhookPayload.Entry.Change.Value value = change.getValue();
            String phoneNumberId = value.getMetadata().getPhoneNumberId();

            // Busca a loja pelo Phone Number ID
            Optional<Store> storeOpt = storeRepository.findByPhoneNumberId(phoneNumberId);
            if (storeOpt.isEmpty()) {
                log.warn("Loja não encontrada para Phone Number ID: {}", phoneNumberId);
                return;
            }

            Store store = storeOpt.get();

            // Processa mensagens recebidas
            if (value.getMessages() != null && !value.getMessages().isEmpty()) {
                processMessages(value, store);
            }

            // Processa status de mensagens enviadas
            if (value.getStatuses() != null && !value.getStatuses().isEmpty()) {
                processStatuses(value, store);
            }

            // Processa contatos (atualiza nome do cliente)
            if (value.getContacts() != null && !value.getContacts().isEmpty()) {
                processContacts(value, store);
            }
        }
    }

    private void processMessages(WebhookPayload.Entry.Change.Value value, Store store) {
        for (WebhookPayload.Entry.Change.Value.Message msg : value.getMessages()) {
            String customerPhone = msg.getFrom();
            String messageId = msg.getId();
            long timestamp = Long.parseLong(msg.getTimestamp());

            // Busca ou cria o cliente
            Customer customer = customerRepository
                .findByPhoneAndStoreId(customerPhone, store.getId())
                .orElseGet(() -> {
                    Customer newCustomer = Customer.builder()
                        .phone(customerPhone)
                        .store(store)
                        .build();
                    return customerRepository.save(newCustomer);
                });

            // Extrai o texto da mensagem
            String messageBody = extractMessageBody(msg);

            // Verifica se a mensagem já foi processada
            if (messageRepository.findByExternalId(messageId).isPresent()) {
                log.debug("Mensagem já processada: {}", messageId);
                continue;
            }

            // Cria a mensagem
            Message message = Message.builder()
                .externalId(messageId)
                .body(messageBody)
                .direction(Message.MessageDirection.IN)
                .status(Message.MessageStatus.RECEIVED)
                .timestamp(LocalDateTime.ofInstant(
                    Instant.ofEpochSecond(timestamp), 
                    ZoneId.systemDefault()))
                .customer(customer)
                .store(store)
                .build();

            messageRepository.save(message);
            log.info("Mensagem recebida salva - ID: {}, Cliente: {}, Loja: {}", 
                messageId, customerPhone, store.getName());

            // TODO: Aqui será integrado o processamento de IA
            // processWithAI(message);
        }
    }

    private String extractMessageBody(WebhookPayload.Entry.Change.Value.Message msg) {
        if (msg.getText() != null) {
            return msg.getText().getBody();
        }
        if (msg.getImage() != null && msg.getImage().getCaption() != null) {
            return "[Imagem] " + msg.getImage().getCaption();
        }
        if (msg.getVideo() != null && msg.getVideo().getCaption() != null) {
            return "[Vídeo] " + msg.getVideo().getCaption();
        }
        if (msg.getAudio() != null) {
            return "[Áudio]";
        }
        if (msg.getDocument() != null) {
            return "[Documento] " + (msg.getDocument().getCaption() != null 
                ? msg.getDocument().getCaption() 
                : msg.getDocument().getFilename());
        }
        return "[Mensagem de tipo: " + msg.getType() + "]";
    }

    private void processStatuses(WebhookPayload.Entry.Change.Value value, Store store) {
        for (WebhookPayload.Entry.Change.Value.Status status : value.getStatuses()) {
            String messageId = status.getId();
            
            messageRepository.findByExternalId(messageId).ifPresent(message -> {
                Message.MessageStatus newStatus = mapStatus(status.getStatus());
                if (newStatus != null && message.getStatus() != newStatus) {
                    message.setStatus(newStatus);
                    messageRepository.save(message);
                    log.debug("Status atualizado - Mensagem: {}, Status: {}", messageId, newStatus);
                }
            });
        }
    }

    private Message.MessageStatus mapStatus(String status) {
        return switch (status.toLowerCase()) {
            case "sent" -> Message.MessageStatus.SENT;
            case "delivered" -> Message.MessageStatus.DELIVERED;
            case "read" -> Message.MessageStatus.READ;
            case "failed" -> Message.MessageStatus.FAILED;
            default -> null;
        };
    }

    private void processContacts(WebhookPayload.Entry.Change.Value value, Store store) {
        for (WebhookPayload.Entry.Change.Value.Contact contact : value.getContacts()) {
            String customerPhone = value.getMessages().get(0).getFrom();
            String customerName = contact.getProfile().getName();

            customerRepository.findByPhoneAndStoreId(customerPhone, store.getId())
                .ifPresent(customer -> {
                    if (customer.getName() == null || !customer.getName().equals(customerName)) {
                        customer.setName(customerName);
                        customerRepository.save(customer);
                        log.debug("Nome do cliente atualizado - Phone: {}, Nome: {}", 
                            customerPhone, customerName);
                    }
                });
        }
    }
}

