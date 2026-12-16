package com.example.clase1.Service;

import java.util.List;

import com.example.clase1.repository.Tickets;

public interface TicketService {
    List<Tickets> findAll();
    Tickets findById(Long id);
    Tickets save(Tickets ticket);
    void deleteById(Long id);
}
