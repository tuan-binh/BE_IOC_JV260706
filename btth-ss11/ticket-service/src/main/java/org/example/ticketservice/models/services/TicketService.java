package org.example.ticketservice.models.services;

import org.example.ticketservice.models.entities.Ticket;

public interface TicketService {
    Ticket findById(Long id);

    void buyTicket(Long id);
}
