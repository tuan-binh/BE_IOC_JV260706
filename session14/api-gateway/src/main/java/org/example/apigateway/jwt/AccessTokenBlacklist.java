package org.example.apigateway.jwt;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.ReactiveStringRedisTemplate;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

@Component
@RequiredArgsConstructor
public class AccessTokenBlacklist {
    public static final String KEY_PREFIX = "auth:blacklist:";

    private final ReactiveStringRedisTemplate redis;

    // kiểm tra xem có access token có trong redis không
    // nếu có thì đã đăng xuất rồi
    // nếu chưa thì cho qua

    public Mono<Boolean> contains(String accessToken) {
        // lại cắt đi singature (header.payload.signature)
        String signingInput = accessToken.substring(0,accessToken.lastIndexOf("."));

        try {
            byte[] digest = MessageDigest.getInstance("SHA-256")
                    .digest(signingInput.getBytes(StandardCharsets.US_ASCII));

            return redis.hasKey(KEY_PREFIX + HexFormat.of().formatHex(digest));
        } catch (NoSuchAlgorithmException e) {
            return Mono.error(new IllegalArgumentException(e.getMessage()));
        }
    }

}
