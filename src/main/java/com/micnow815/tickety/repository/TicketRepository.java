package com.micnow815.tickety.repository;

import com.micnow815.tickety.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketRepository extends JpaRepository<Ticket, Long> {
}