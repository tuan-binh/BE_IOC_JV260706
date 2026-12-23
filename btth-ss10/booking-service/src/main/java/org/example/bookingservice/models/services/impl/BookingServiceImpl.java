package org.example.bookingservice.models.services.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.bookingservice.models.dto.requests.BookingReq;
import org.example.bookingservice.models.entities.Booking;
import org.example.bookingservice.models.repositories.BookingRepository;
import org.example.bookingservice.models.services.BookingService;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class BookingServiceImpl implements BookingService {
    private final BookingRepository bookingRepository;
    private final KafkaTemplate<String, Object> kafkaTemplate;

    @Override
    public Booking createBooking(BookingReq req) {
        // thêm mới booking
        Booking booking = bookingRepository.save(
                Booking.builder()
                        .roomName(req.roomName())
                        .customerName(req.customerName())
                        .email(req.email())
                        .status(req.status())
                        .build()
        );

        // gửi thông tin vào kafka
        kafkaTemplate.send(
                "booking-created",
                String.valueOf(booking.getId()),
                booking.getEmail()
        ).whenComplete(
                (result, error) -> {
                    if (error != null) {
                        log.error("Không thể gửi được thông tin");
                    } else {
                        log.info("data = {} | partition = {} | offset = {}",
                                result.getProducerRecord().value(),
                                result.getRecordMetadata().partition(),
                                result.getRecordMetadata().offset()
                        );
                    }
                }
        );

        return booking;
    }
}
