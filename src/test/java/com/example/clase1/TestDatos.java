package com.example.clase1;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.data.domain.PageRequest;
import org.springframework.test.annotation.Commit;

import com.example.clase1.repository.TicketCrudRepository;
import com.example.clase1.repository.TicketJpaRepository;
import com.example.clase1.repository.Tickets;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class TestDatos {

    @Autowired
    private TicketCrudRepository crudRepo;

    @Autowired
    private TicketJpaRepository jpaRepo;

    @Test
    @Commit 
    void probarCrudVsJpa() {
        // 1. CrudRepository: guarda y devuelve Iterable
        crudRepo.save(new Tickets("tablet", "s9"));
        Iterable<Tickets> todosCrud = crudRepo.findAll();
        assertTrue(todosCrud.iterator().hasNext());

        // 2. JpaRepository: guarda en lote, devuelve List y permite paginar
        jpaRepo.saveAllAndFlush(List.of(
            new Tickets("tablet", "s10"),
            new Tickets("laptop", "pro")
        ));

        List<Tickets> todosJpa = jpaRepo.findAll();
        assertTrue(todosJpa.size() >= 3);

        var primeraPagina = jpaRepo.findAll(PageRequest.of(0, 2));
        assertEquals(2, primeraPagina.getContent().size());
    }
}