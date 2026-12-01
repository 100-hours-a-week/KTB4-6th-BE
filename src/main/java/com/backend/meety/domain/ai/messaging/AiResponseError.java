package com.backend.meety.domain.ai.messaging;

import java.util.Set;

public record AiResponseError(
        String code
) {

    private static final Set<String> FINAL_FAILURE_CODES =
            Set.of("invalid_request", "decode_failed", "invalid_audio", "forbidden");

    public boolean isRetryable() {
        return !FINAL_FAILURE_CODES.contains(code);
    }
}
