package com.example.clase1;

import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.clase1.TicketDTO;
import com.example.clase1.repository.TicketRepository;
import com.example.clase1.repository.Tickets;
import com.example.clase1.Service.TicketService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/tickets")
@RequiredArgsConstructor
public class TicketController {

    private final TicketService service;
    private final TicketRepository repository;

    @GetMapping("/{id}")
    public ResponseEntity<TicketDTO> obtener(@PathVariable Long id) {
        Optional<Tickets> opt = repository.findById(id);

        if (opt.isEmpty()) {
            log.warn("Ticket no encontrado con ID: {}", id);
            return ResponseEntity.notFound().build(); // 404 Not Found
        }

        return ResponseEntity.ok(toDTO(opt.get())); // 200 OK
    }

    @PostMapping
    public ResponseEntity<TicketDTO> crear(@RequestBody TicketDTO dto) {
        if (dto.getName() == null || dto.getName().isBlank()) {
            log.warn("Intento de crear ticket con título vacío");
            return ResponseEntity.badRequest().build(); // 400 Bad Request
        }

        Tickets guardado = service.save(toEntity(dto));
        log.info("Ticket creado con ID: {}", guardado.getId());

        return ResponseEntity.status(HttpStatus.CREATED).body(toDTO(guardado)); // 201 Created
    }

    // Mapeo manual usando @Builder de Lombok
    private TicketDTO toDTO(Tickets ticket) {
        return TicketDTO.builder()
                .id(ticket.getId())
                .name(ticket.getName())
                .descripcion(ticket.getDescripcion())
                .notaInterna("Dato interno de soporte")
                .build();
    }

    private Tickets toEntity(TicketDTO dto) {
        return new Tickets(dto.getName(), dto.getDescripcion());
    }
}
