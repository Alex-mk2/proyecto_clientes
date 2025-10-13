package com.proyecto.clientes.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.proyecto.clientes.service.ticketService;
import com.proyecto.clientes.entity.ticketEntity;
import java.util.List;

@RestController
@RequestMapping("/tickets")
public class ticketController{

    @Autowired
    private ticketService ticketService;


    @GetMapping()
    public ResponseEntity<List<ticketEntity>> getAllTickets(){
        List<ticketEntity> tickets = ticketService.getAllTickets();
        return ResponseEntity.ok().body(tickets);
    }

    @PostMapping()
    public ResponseEntity<ticketEntity> saveTicket(ticketEntity ticket){
        ticketEntity newTicket = ticketService.createTicket(ticket);
        return ResponseEntity.ok().body(newTicket);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ticketEntity> updateTicket(@PathVariable Long id, @RequestBody ticketEntity ticketDetails) {
        ticketEntity updatedTicket = ticketService.updateTicket(id, ticketDetails);
        if (updatedTicket != null) {
            return ResponseEntity.ok(updatedTicket);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTicket(@PathVariable Long id) {
        ticketService.deleteTicket(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ticketEntity> getTicketById(@PathVariable Long id) {
        ticketEntity ticket = ticketService.getTicketById(id);
        if (ticket != null) {
            return ResponseEntity.ok().body(ticket);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
