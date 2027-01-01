package org.example.identityservice.models.dto.responses;

import java.util.List;
import java.util.Set;

public record JwtRes(
        String accessToken,
        String refreshToken,
        String type,
        Set<String> role
) {
}
