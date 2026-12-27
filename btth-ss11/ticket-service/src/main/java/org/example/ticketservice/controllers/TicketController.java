package org.example.ticketservice.controllers;

import lombok.RequiredArgsConstructor;
import org.example.ticketservice.models.services.TicketService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/tickets")
@RequiredArgsConstructor
public class TicketController {
    private final TicketService ticketService;

    @GetMapping("/{ticketId}")
    public ResponseEntity<?> findById(@PathVariable Long ticketId) {
        return ResponseEntity.ok(ticketService.findById(ticketId));
    }

    @PostMapping("/{ticketId}/buy")
    public ResponseEntity<?> buyTicket(@PathVariable Long ticketId) {
        ticketService.buyTicket(ticketId);
        return ResponseEntity.ok("Buy Ticket Successfully");
    }

}
