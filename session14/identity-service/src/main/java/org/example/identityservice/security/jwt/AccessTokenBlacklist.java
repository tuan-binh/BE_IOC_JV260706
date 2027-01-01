package org.example.identityservice.security.jwt;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Duration;
import java.time.Instant;
import java.util.HexFormat;

@Component
@RequiredArgsConstructor
public class AccessTokenBlacklist {

    public static final String KEY_PREFIX = "auth:blacklist:";

    private final StringRedisTemplate redis;

    // auth:blacklist:<access token> đi mã hóa nó bằng messagedigit SHA-256

    // phương thức lưu trữ vào redis
    public void revoked(String accessToken, Instant expiresAt) {
        // chúng ta cần phải biết được thời gian để set TTL cho redis tự động xóa khi hết hạn
        Duration ttl = Duration.between(Instant.now(), expiresAt);
        if(!ttl.isNegative() && !ttl.isZero()) {
            // vì thời gian ở trong redis nó convert về milis ->
            redis.opsForValue().set(keyFor(accessToken),"1",ttl.plusMillis(1));
        }
    }

    // phương thức mã hóa key của redis
    public String keyFor(String accessToken) {
        // ở đây chỉ lấy 2 giá trị headers.payload của JWT thôi
        // header.payload.signature
        String singingInput = accessToken.substring(0,accessToken.lastIndexOf("."));

        try {
            byte[] digest = MessageDigest.getInstance("SHA-256")
                    .digest(singingInput.getBytes(StandardCharsets.US_ASCII));

            return KEY_PREFIX + HexFormat.of().formatHex(digest);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

}
