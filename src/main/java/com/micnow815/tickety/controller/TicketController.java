package com.micnow815.tickety.controller;

import com.micnow815.tickety.entity.Ticket;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class TicketController {

    @GetMapping("/tickets")
    public List<Ticket> getTickets() {

        Ticket ticket1 = new Ticket(
                1L,
                "Cannot login",
                "User cannot access account",
                "OPEN"
        );

        return List.of(ticket1);
    }
}