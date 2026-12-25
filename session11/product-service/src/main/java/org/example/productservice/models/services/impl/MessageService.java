package org.example.productservice.models.services.impl;

import lombok.RequiredArgsConstructor;
import org.example.productservice.configs.RedisConfig;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MessageService {
    // để gửi được dữ liệu đi cần phải tiêm ra đối tượng
    private final StringRedisTemplate stringRedisTemplate;

    public void sendMessage(String message) {
        stringRedisTemplate.convertAndSend(
                RedisConfig.CHANNEL_NOTIFICATION,
                message
        );
    }

}
