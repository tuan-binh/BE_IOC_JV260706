package org.example.notiservice.services;

import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MailListener {
    private final MailService mailService;

    @KafkaListener(
            topics = "booking-created",
            groupId = "notify-group"
    )
    public void mailListener(String email) {
        mailService.sendTextMail(email,"Đơn đặt phòng đã đặt thành công","Cảm ơn bạn đã tin tưởng và ủng hộ");
    }

}
