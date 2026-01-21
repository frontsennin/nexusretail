package com.nexusretail.dto;

import lombok.Data;

@Data
public class WebhookVerificationRequest {
    private String hub_mode;
    private String hub_verify_token;
    private String hub_challenge;
}

