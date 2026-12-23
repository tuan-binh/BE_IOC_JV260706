package org.example.notiservice.services;

import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MailListener {
    private final MailService mailService;

    @KafkaListener(
            topics = "order-created",
            groupId = "notify-group"
    )
    public void mailListener(String email) {
        mailService.sendTextMail(email,"Đơn hàng đã đặt thành công","Cảm ơn bạn đã tin tưởng và đặt hàng");
    }

}
