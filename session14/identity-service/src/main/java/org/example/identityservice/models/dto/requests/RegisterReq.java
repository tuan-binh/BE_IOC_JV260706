package org.example.identityservice.models.dto.requests;

public record RegisterReq(
        String fullName,
        String username,
        String password
) {
}
