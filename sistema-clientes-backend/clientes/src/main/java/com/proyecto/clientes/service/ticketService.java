package com.proyecto.clientes.service;
import org.springframework.stereotype.Service;
import com.proyecto.clientes.repository.ticketRepository;
import com.proyecto.clientes.entity.ticketEntity;
import java.util.List;

@Service
public class ticketService{
    private final ticketRepository ticketRepository;

    public ticketService(ticketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    public ticketEntity createTicket(ticketEntity ticket) {
        return ticketRepository.save(ticket);
    }

    public ticketEntity getTicketById(Long id) {
        return ticketRepository.findById(id).orElse(null);
    }

    public ticketEntity updateTicket(Long id, ticketEntity ticketDetails) {
        ticketEntity ticket = getTicketById(id);
        if (ticket != null) {
            ticket.setAsunto(ticketDetails.getAsunto());
            ticket.setDescripcion(ticketDetails.getDescripcion());
            ticket.setEstado(ticketDetails.getEstado());
            ticket.setPrioridad(ticketDetails.getPrioridad());
            return ticketRepository.save(ticket);
        }
        return null;
    }

    public void deleteTicket(Long id) {
        ticketRepository.deleteById(id);
    }

    public List<ticketEntity> getAllTickets() {
        return ticketRepository.findAll();
    }
}
