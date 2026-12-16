package com.example.clase1.ServiceImpl;


import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.clase1.Service.TicketService;
import com.example.clase1.repository.TicketRepository;
import com.example.clase1.repository.Tickets;

@Service
public class TicketServiceImpl implements TicketService {

    private final TicketRepository repository;

    public TicketServiceImpl(TicketRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Tickets> findAll() {
        return repository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Tickets findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ticket no encontrado con ID: " + id));
    }

    @Override
    @Transactional
    public Tickets save(Tickets ticket) {
        Tickets guardado = repository.save(ticket);

        if (guardado.getName() == null || guardado.getName().isBlank()) {
            throw new IllegalArgumentException("El nombre del ticket es obligatorio");
        }
        return guardado;
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        Tickets ticket = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("No se puede eliminar, ID no existe: " + id));
        repository.deleteById(ticket.getId());
    }
}

