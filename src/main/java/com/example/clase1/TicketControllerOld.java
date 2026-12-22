package com.example.clase1;

import java.util.List;
import org.springframework.web.bind.annotation.*;

import com.example.clase1.repository.Tickets;
import com.example.clase1.Service.TicketService;

//@RestController
//@RequestMapping("/tickets")
public class TicketControllerOld {

	
    private final TicketService service;

    public TicketControllerOld(TicketService service) {
        this.service = service;
    }

    @GetMapping
    public List<Tickets> listar() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Tickets obtener(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public Tickets crear(@RequestBody Tickets ticket) {
        return service.save(ticket);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.deleteById(id);
    }
}
