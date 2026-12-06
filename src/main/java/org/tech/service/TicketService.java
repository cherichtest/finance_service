package org.tech.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.tech.dto.request.CreateTicketRequest;
import org.tech.entity.Ticket;
import org.tech.repository.TicketRepository;

@Service
@RequiredArgsConstructor
public class TicketService {

    private final TicketRepository ticketRepository;

    @Transactional
    public void createTicket(CreateTicketRequest request) {
        Ticket ticket = new Ticket();
        ticket.setName(request.getName().trim());
        ticket.setEmail(request.getEmail().trim());
        ticket.setMessage(request.getMessage().trim());

        ticketRepository.save(ticket);
    }
}