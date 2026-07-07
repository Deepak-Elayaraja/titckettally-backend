package com.example.demo.service;

import com.example.demo.dto.TicketDTO;
import com.example.demo.entity.Event;
import com.example.demo.entity.SystemUser;
import com.example.demo.entity.Ticket;
import com.example.demo.exception.BusinessValidationException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.EventRepository;
import com.example.demo.repository.SystemUserRepository;
import com.example.demo.repository.TicketRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class TicketService {

    private final TicketRepository ticketRepository;
    private final EventRepository eventRepository;
    private final SystemUserRepository userRepository;

    public TicketService(TicketRepository ticketRepository,
                         EventRepository eventRepository,
                         SystemUserRepository userRepository) {
        this.ticketRepository = ticketRepository;
        this.eventRepository = eventRepository;
        this.userRepository = userRepository;
    }

    public List<TicketDTO> getTicketsByUser(Long userId) {
        return ticketRepository.findByUser_Id(userId).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public List<TicketDTO> getAllTickets() {
        return ticketRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public TicketDTO purchaseTicket(TicketDTO ticketDto) {
        Event event = eventRepository.findById(ticketDto.getEventId())
                .orElseThrow(() -> new ResourceNotFoundException("Event not found"));

        String tierType = ticketDto.getTierType().toUpperCase();

        // Check remaining capacity and decrement
        if ("VIP".equals(tierType)) {
            if (event.getVipRemaining() == null || event.getVipRemaining() <= 0) {
                throw new BusinessValidationException("No VIP tickets available for this event");
            }
            event.setVipRemaining(event.getVipRemaining() - 1);
        } else if ("REGULAR".equals(tierType)) {
            if (event.getRegularRemaining() == null || event.getRegularRemaining() <= 0) {
                throw new BusinessValidationException("No Regular tickets available for this event");
            }
            event.setRegularRemaining(event.getRegularRemaining() - 1);
        } else {
            throw new BusinessValidationException("Invalid tier type: " + tierType);
        }

        eventRepository.save(event);

        SystemUser user = userRepository.findById(ticketDto.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Ticket ticket = new Ticket();
        ticket.setSerialNumber(UUID.randomUUID().toString().toUpperCase());
        ticket.setPurchaseTime(LocalDateTime.now());
        ticket.setEvent(event);
        ticket.setUser(user);
        ticket.setHolder(user);
        ticket.setTierType(tierType);

        return toDTO(ticketRepository.save(ticket));
    }

    @Transactional
    public TicketDTO manualBook(Ticket ticket) {
        ticket.setSerialNumber(UUID.randomUUID().toString().toUpperCase());
        ticket.setPurchaseTime(LocalDateTime.now());
        return toDTO(ticketRepository.save(ticket));
    }

    @Transactional
    public TicketDTO updateTicket(Long id, Ticket updated) {
        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket not found with id: " + id));
        ticket.setSerialNumber(updated.getSerialNumber());
        return toDTO(ticketRepository.save(ticket));
    }

    @Transactional
    public void cancelTicket(Long id) {
        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket not found with id: " + id));

        // Restore capacity on the event
        Event event = ticket.getEvent();
        if (event != null && ticket.getTierType() != null) {
            if ("VIP".equals(ticket.getTierType())) {
                event.setVipRemaining((event.getVipRemaining() != null ? event.getVipRemaining() : 0) + 1);
            } else if ("REGULAR".equals(ticket.getTierType())) {
                event.setRegularRemaining((event.getRegularRemaining() != null ? event.getRegularRemaining() : 0) + 1);
            }
            eventRepository.save(event);
        }

        ticketRepository.deleteById(id);
    }

    private TicketDTO toDTO(Ticket ticket) {
        TicketDTO dto = new TicketDTO();
        dto.setId(ticket.getId());
        dto.setSerialNumber(ticket.getSerialNumber());
        dto.setPurchaseTime(ticket.getPurchaseTime());
        if (ticket.getEvent() != null) dto.setEventId(ticket.getEvent().getId());
        if (ticket.getUser() != null) dto.setUserId(ticket.getUser().getId());
        dto.setTierType(ticket.getTierType());
        return dto;
    }
}
