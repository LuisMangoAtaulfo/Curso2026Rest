package com.example.clase1.repository;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketJpaRepository extends JpaRepository<Tickets, Long> {
	
}
