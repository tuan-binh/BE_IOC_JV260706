package org.example.ticketservice.models.services.impl;

import lombok.RequiredArgsConstructor;
import org.example.ticketservice.exceptions.HttpNotFoundException;
import org.example.ticketservice.models.entities.Ticket;
import org.example.ticketservice.models.repositories.TicketRepository;
import org.example.ticketservice.models.services.TicketService;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
public class TicketServiceImpl implements TicketService {
    private final TicketRepository ticketRepository;
    private final RedissonClient redissonClient;

    @Override
    @Cacheable(
            value = "tickets",
            key = "#id"
    )
    public Ticket findById(Long id) {
        return ticketRepository.findById(id).orElseThrow(() -> new HttpNotFoundException("Ticket not found"));
    }

    @Override
    public void buyTicket(Long id) {
        // 1. Tạo được khóa
        RLock lock = redissonClient.getLock("lock:ticket:" + id);

        try {
            boolean isLocked = lock.tryLock(
                    10,
                    30,
                    TimeUnit.SECONDS
            );

            if (isLocked) {
                // trường hợp lấy được khóa rồi thì thực hiện đi
                // thực hiện logic mua hàng

                // Thực hiện tìm ra sản phẩm
                Ticket ticket = ticketRepository.findById(id)
                        .orElseThrow(() -> new HttpNotFoundException("Ticket not found with id = " + id));
                // Trừ số lượng stock
                if (ticket.getStock() == 0) {
                    System.err.println("Vé đã hết hàng");
                } else {
                    ticket.setStock(ticket.getStock() - 1);
                    // lưu vào db
                    ticketRepository.save(ticket);
                }

            } else {
                System.err.println("Hệ thống đang bận, vui lòng chờ trong giây lát");
            }

        } catch (InterruptedException e) {
            // Khởi động lại và phải chờ
            Thread.currentThread().interrupt();
        } finally {
            if(lock.isHeldByCurrentThread()) {
                lock.unlock();
            }
        }
    }
}
