package org.example.identityservice.models.dto.requests;

public record LoginReq(
        String username,
        String password
) {
}
