package com.example.clase1.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketRepository extends JpaRepository<Tickets, Long> {

    // Busca coincidencias parciales en 'name' ignorando mayúsculas/minúsculas
    List<Tickets> findByNameContainingIgnoreCase(String name);

    // Busca por texto en 'descripcion' y ordena por ID descendente
    List<Tickets> findByDescripcionContainingOrderByIdDesc(String palabra);

    // Busca un ticket por nombre exacto o descripción exacta
    List<Tickets> findByNameOrDescripcion(String name, String descripcion);
}
