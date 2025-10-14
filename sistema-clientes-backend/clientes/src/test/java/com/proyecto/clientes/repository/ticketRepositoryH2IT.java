package com.proyecto.clientes.repository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import com.proyecto.clientes.entity.ticketEntity;

@DataJpaTest
public class ticketRepositoryH2IT{

    @Autowired
    private ticketRepository ticketRepository;

    @Test
    void createTicket(){
        ticketEntity ticket = new ticketEntity();
        ticket.setDescripcion("Problema con el producto");
        ticket.setEstado("Abierto");
        ticketRepository.save(ticket);
        Long idGenerado = ticket.getId_ticket();
        ticketEntity foundTicket = ticketRepository.findById(idGenerado).orElse(null);
        assert foundTicket != null;
        assert foundTicket.getDescripcion().equals("Problema con el producto");
        assert foundTicket.getEstado().equals("Abierto");
    }

    @Test
    void findByIdTicket() {
        ticketEntity ticket = new ticketEntity();
        ticket.setDescripcion("Consulta sobre el servicio");
        ticket.setEstado("Cerrado");
        ticketRepository.save(ticket);
        Long idGenerado = ticket.getId_ticket();
        ticketEntity foundTicket = ticketRepository.findById(idGenerado).orElse(null);
        assert foundTicket != null;
        assert foundTicket.getDescripcion().equals("Consulta sobre el servicio");
        assert foundTicket.getEstado().equals("Cerrado");
    }

    @Test
    void deleteByIdTicket() {
        ticketEntity ticket = new ticketEntity();
        ticket.setDescripcion("Problema con la factura");
        ticket.setEstado("Abierto");
        ticketRepository.save(ticket);
        Long idGenerado = ticket.getId_ticket();
        ticketRepository.deleteById(idGenerado);
        ticketEntity foundTicket = ticketRepository.findById(idGenerado).orElse(null);
        assert foundTicket == null;
    }

    @Test
    void updateTicket() {
        ticketEntity ticket = new ticketEntity();
        ticket.setDescripcion("Problema con el pago");
        ticket.setEstado("Abierto");
        ticketRepository.save(ticket);
        ticket.setDescripcion("Problema con el pago - Actualizado");
        ticketRepository.save(ticket);
        Long idGenerado = ticket.getId_ticket();
        ticketEntity foundTicket = ticketRepository.findById(idGenerado).orElse(null);
        assert foundTicket != null;
        assert foundTicket.getDescripcion().equals("Problema con el pago - Actualizado");
    }
}
