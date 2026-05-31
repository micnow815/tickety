package com.micnow815.tickety.service;

import com.micnow815.tickety.dto.CreateTicketRequest;
import com.micnow815.tickety.entity.Ticket;
import com.micnow815.tickety.repository.TicketRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TicketService {

    private final TicketRepository ticketRepository;

    public TicketService(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    public List<Ticket> getAllTickets() {
        return ticketRepository.findAll();
    }

    public Ticket createTicket(CreateTicketRequest request) {
        Ticket ticket = new Ticket(
                request.getTitle(),
                request.getDescription()
        );

        return ticketRepository.save(ticket);
    }

    public Ticket getTicketById(Long id) {
        return ticketRepository.findById(id)
                .orElseThrow();
    }

    public Ticket resolveTicket(Long id) {
        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow();

        ticket.setStatus("RESOLVED");
        return ticketRepository.save(ticket);
    }
}