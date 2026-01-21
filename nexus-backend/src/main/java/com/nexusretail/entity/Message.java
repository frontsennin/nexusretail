package com.nexusretail.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "messages", indexes = {
    @Index(name = "idx_external_id", columnList = "external_id"),
    @Index(name = "idx_customer_store", columnList = "customer_id, store_id"),
    @Index(name = "idx_timestamp", columnList = "timestamp")
})
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Message {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "external_id", nullable = false, unique = true)
    private String externalId; // ID da mensagem vindo da Meta

    @Column(nullable = false, columnDefinition = "TEXT")
    private String body; // Conteúdo da mensagem

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MessageDirection direction; // IN ou OUT

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private MessageStatus status = MessageStatus.RECEIVED;

    @Column(nullable = false)
    private LocalDateTime timestamp; // Timestamp da mensagem

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "store_id", nullable = false)
    private Store store;

    @Column(name = "created_at", nullable = false, updatable = false)
    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();

    public enum MessageDirection {
        IN,  // Mensagem recebida do cliente
        OUT  // Mensagem enviada pela IA/lojista
    }

    public enum MessageStatus {
        RECEIVED,
        SENT,
        DELIVERED,
        READ,
        FAILED
    }
}

