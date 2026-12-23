package org.example.orderservice.models.services.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.orderservice.models.dto.req.OrderReq;
import org.example.orderservice.models.entities.Order;
import org.example.orderservice.models.repositories.OrderRepository;
import org.example.orderservice.models.services.OrderService;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;
    private final KafkaTemplate<String, Object> kafkatemplate;

    @Override
    public Order createOrder(OrderReq req) {
        // chuyển đổi request sang entity xong lưu vào db
        Order order = orderRepository.save(
                Order.builder()
                        .customerName(req.customerName())
                        .email(req.email())
                        .total(req.total())
                        .build()
        );

        // thực hiện hành động producer gửi vào kafka
        kafkatemplate.send(
                        "order-created",
                        String.valueOf(order.getId()),
                        order.getEmail()
                )
                .whenComplete((result, error) -> {
                    if (error != null) {
                        log.error("Không thể gửi được thông tin đi");
                    } else {
                        log.info("partition={}, offset={}",
                                result.getRecordMetadata().partition(),
                                result.getRecordMetadata().offset()
                        );
                    }
                });

        return order;
    }
}
