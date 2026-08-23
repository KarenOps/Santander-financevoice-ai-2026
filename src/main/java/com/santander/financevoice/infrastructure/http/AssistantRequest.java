package com.santander.financevoice.infrastructure.http;

import jakarta.validation.constraints.NotBlank;

public record AssistantRequest(
        @NotBlank String message
) {
}
