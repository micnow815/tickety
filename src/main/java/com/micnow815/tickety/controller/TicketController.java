package com.micnow815.tickety.controller;

import com.micnow815.tickety.entity.Ticket;
import com.micnow815.tickety.service.TicketService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import com.micnow815.tickety.dto.CreateTicketRequest;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import jakarta.validation.Valid;

@RestController
public class TicketController {

    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @GetMapping("/tickets")
    public List<Ticket> getTickets() {
        return ticketService.getAllTickets();
    }

    @PostMapping("/tickets")
    public Ticket createTicket(@Valid @RequestBody CreateTicketRequest request) {
     return ticketService.createTicket(request);
    }

    @GetMapping("/tickets/{id}")
    public Ticket getTicketById(@PathVariable Long id) {
        return ticketService.getTicketById(id);
    }

    @PatchMapping("/tickets/{id}/resolve")
    public Ticket resolveTicket(@PathVariable Long id) {
        return ticketService.resolveTicket(id);
    }
}