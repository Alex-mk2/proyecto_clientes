package com.proyecto.clientes;

import com.proyecto.clientes.repository.ticketRepository;
import com.proyecto.clientes.service.ticketService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import com.proyecto.clientes.entity.ticketEntity;

import static org.mockito.Mockito.when;

public class TicketsTest {
    @InjectMocks
    private ticketService ticketService;

    @Mock
    private ticketRepository ticketRepository;

    @BeforeEach
    public void setUp(){
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testCreateTicket() {
        ticketEntity ticket = new ticketEntity();
        ticket.setId_ticket(1L);
        ticket.setId_usuario(1L);
        ticket.setId_cliente(1L);
        ticket.setAsunto("Problema con el producto");
        ticket.setDescripcion("El producto no funciona correctamente");
        ticket.setEstado("Abierto");
        ticket.setPrioridad("Alta");
        ticketRepository.save(ticket);
        when(ticketRepository.save(ticket)).thenReturn(ticket);
        ticketEntity createdTicket = ticketService.createTicket(ticket);
        assert createdTicket != null;
        assert createdTicket.getAsunto().equals("Problema con el producto");
        assert createdTicket.getEstado().equals("Abierto");
    }

    @Test
    public void testGetTicketById() {
        ticketEntity ticket = new ticketEntity();
        ticket.setId_ticket(1L);
        ticket.setId_usuario(1L);
        ticket.setId_cliente(1L);
        ticket.setAsunto("Problema con el producto");
        ticket.setDescripcion("El producto no funciona correctamente");
        ticket.setEstado("Abierto");
        ticket.setPrioridad("Alta");
        ticketRepository.save(ticket);
        when(ticketRepository.findById(1L)).thenReturn(java.util.Optional.of(ticket));
        ticketEntity foundTicket = ticketService.getTicketById(1L);
        assert foundTicket != null;
        assert foundTicket.getAsunto().equals("Problema con el producto");
        assert foundTicket.getEstado().equals("Abierto");
    }

    @Test
    public void testUpdateTicket() {
        ticketEntity ticket = new ticketEntity();
        ticket.setId_ticket(1L);
        ticket.setId_usuario(1L);
        ticket.setId_cliente(1L);
        ticket.setAsunto("Problema con el producto");
        ticket.setDescripcion("El producto no funciona correctamente");
        ticket.setEstado("Abierto");
        ticket.setPrioridad("Alta");
        ticketRepository.save(ticket);
        when(ticketRepository.findById(1L)).thenReturn(java.util.Optional.of(ticket));
        ticketEntity ticketDetails = new ticketEntity();
        ticketDetails.setAsunto("Problema resuelto");
        ticketDetails.setDescripcion("El problema ha sido solucionado");
        ticketDetails.setEstado("Cerrado");
        ticketDetails.setPrioridad("Baja");
        when(ticketRepository.save(ticket)).thenReturn(ticket);
        ticketEntity updatedTicket = ticketService.updateTicket(1L, ticketDetails);
        assert updatedTicket != null;
        assert updatedTicket.getAsunto().equals("Problema resuelto");
        assert updatedTicket.getEstado().equals("Cerrado");
    }

    @Test
    public void testDeleteTicket() {
        ticketEntity ticket = new ticketEntity();
        ticket.setId_ticket(1L);
        ticket.setId_usuario(1L);
        ticket.setId_cliente(1L);
        ticket.setAsunto("Problema con el producto");
        ticket.setDescripcion("El producto no funciona correctamente");
        ticket.setEstado("Abierto");
        ticket.setPrioridad("Alta");
        ticketRepository.save(ticket);
        ticketService.deleteTicket(1L);
        when(ticketRepository.findById(1L)).thenReturn(java.util.Optional.empty());
        ticketEntity deletedTicket = ticketService.getTicketById(1L);
        assert deletedTicket == null;

    }
}