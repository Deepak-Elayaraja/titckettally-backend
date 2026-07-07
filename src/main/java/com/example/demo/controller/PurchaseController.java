package com.example.demo.controller;

import com.example.demo.dto.PurchaseRequestDto;
import com.example.demo.dto.TicketDTO;
import com.example.demo.entity.Ticket;
import com.example.demo.service.TicketService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/purchase")
public class PurchaseController {

    private final TicketService ticketService;

    public PurchaseController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @GetMapping("/user/{userId}")
    @PreAuthorize("hasRole('TICKET_HOLDER') or hasRole('SYSTEM_ADMIN')")
    public ResponseEntity<List<TicketDTO>> getTicketsByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(ticketService.getTicketsByUser(userId));
    }

    @GetMapping("/all")
    @PreAuthorize("hasRole('SYSTEM_ADMIN')")
    public ResponseEntity<List<TicketDTO>> getAllTickets() {
        return ResponseEntity.ok(ticketService.getAllTickets());
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('SYSTEM_ADMIN', 'TICKET_HOLDER', 'EVENT_ORGANIZER')")
    public ResponseEntity<TicketDTO> purchaseTicket(@Valid @RequestBody PurchaseRequestDto dto,
                                                     @RequestParam Long userId) {
        TicketDTO ticketDTO = new TicketDTO();
        ticketDTO.setEventId(dto.getEventId());
        ticketDTO.setTierType(dto.getTierType());
        ticketDTO.setUserId(userId);
        return ResponseEntity.ok(ticketService.purchaseTicket(ticketDTO));
    }

    @PostMapping("/manual")
    @PreAuthorize("hasAnyRole('SYSTEM_ADMIN', 'EVENT_ORGANIZER')")
    public ResponseEntity<TicketDTO> manualBook(@Valid @RequestBody Ticket ticket) {
        return ResponseEntity.ok(ticketService.manualBook(ticket));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('SYSTEM_ADMIN', 'EVENT_ORGANIZER')")
    public ResponseEntity<TicketDTO> updateTicket(@PathVariable Long id, @Valid @RequestBody Ticket updated) {
        return ResponseEntity.ok(ticketService.updateTicket(id, updated));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<String> cancelTicket(@PathVariable Long id) {
        ticketService.cancelTicket(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body("Ticket cancelled successfully.");
    }
}
