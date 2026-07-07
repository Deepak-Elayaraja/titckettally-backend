package com.example.demo.service;

import com.example.demo.dto.EventDTO;
import com.example.demo.entity.Event;
import com.example.demo.entity.Ticket;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.EventRepository;
import com.example.demo.repository.GateLogRepository;
import com.example.demo.repository.ReportRepository;
import com.example.demo.repository.TicketRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class EventService {

    private final EventRepository eventRepository;
    private final TicketRepository ticketRepository;
    private final ReportRepository reportRepository;
    private final GateLogRepository gateLogRepository;

    public EventService(EventRepository eventRepository,
                        TicketRepository ticketRepository,
                        ReportRepository reportRepository,
                        GateLogRepository gateLogRepository) {
        this.eventRepository = eventRepository;
        this.ticketRepository = ticketRepository;
        this.reportRepository = reportRepository;
        this.gateLogRepository = gateLogRepository;
    }

    public Page<EventDTO> getAllEvents(Pageable pageable) {
        return eventRepository.findAll(pageable).map(this::toDTO);
    }

    public Optional<EventDTO> getEventById(Long id) {
        return eventRepository.findById(id).map(this::toDTO);
    }

    public EventDTO createEvent(EventDTO eventDto) {
        Event event = toEntity(eventDto);
        return toDTO(eventRepository.save(event));
    }

    public EventDTO updateEvent(Long id, EventDTO updatedDto) {
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found with id: " + id));
        event.setTitle(updatedDto.getTitle());
        event.setVenue(updatedDto.getVenue());
        event.setStartTime(updatedDto.getStartTime());
        if (updatedDto.getStatus() != null) {
            event.setStatus(Event.EventStatus.valueOf(updatedDto.getStatus()));
        }
        // Update pricing fields if provided
        if (updatedDto.getVipPrice() != null) event.setVipPrice(updatedDto.getVipPrice());
        if (updatedDto.getVipCapacity() != null) {
            event.setVipCapacity(updatedDto.getVipCapacity());
            event.setVipRemaining(updatedDto.getVipCapacity());
        }
        if (updatedDto.getRegularPrice() != null) event.setRegularPrice(updatedDto.getRegularPrice());
        if (updatedDto.getRegularCapacity() != null) {
            event.setRegularCapacity(updatedDto.getRegularCapacity());
            event.setRegularRemaining(updatedDto.getRegularCapacity());
        }
        return toDTO(eventRepository.save(event));
    }

    @Transactional
    public void deleteEvent(Long id) {
        if (!eventRepository.existsById(id)) {
            throw new ResourceNotFoundException("Event not found with id: " + id);
        }

        // 1. Delete gate_logs for each ticket belonging to this event
        List<Ticket> tickets = ticketRepository.findByEvent_Id(id);
        for (Ticket ticket : tickets) {
            gateLogRepository.deleteByTicket_Id(ticket.getId());
        }

        // 2. Delete all tickets for this event
        ticketRepository.deleteByEvent_Id(id);

        // 3. Delete all reports for this event
        reportRepository.deleteByEvent_Id(id);

        // 4. Finally delete the event itself
        eventRepository.deleteById(id);
    }

    private EventDTO toDTO(Event event) {
        EventDTO dto = new EventDTO();
        dto.setId(event.getId());
        dto.setTitle(event.getTitle());
        dto.setVenue(event.getVenue());
        dto.setStartTime(event.getStartTime());
        dto.setStatus(event.getStatus() != null ? event.getStatus().name() : null);
        dto.setVipPrice(event.getVipPrice());
        dto.setVipCapacity(event.getVipCapacity());
        dto.setVipRemaining(event.getVipRemaining());
        dto.setRegularPrice(event.getRegularPrice());
        dto.setRegularCapacity(event.getRegularCapacity());
        dto.setRegularRemaining(event.getRegularRemaining());
        return dto;
    }

    private Event toEntity(EventDTO dto) {
        Event event = new Event();
        event.setTitle(dto.getTitle());
        event.setVenue(dto.getVenue());
        event.setStartTime(dto.getStartTime());
        if (dto.getStatus() != null) {
            event.setStatus(Event.EventStatus.valueOf(dto.getStatus()));
        } else {
            event.setStatus(Event.EventStatus.DRAFT);
        }
        event.setVipPrice(dto.getVipPrice());
        event.setVipCapacity(dto.getVipCapacity());
        // Initialize remaining = capacity on creation
        event.setVipRemaining(dto.getVipCapacity());
        event.setRegularPrice(dto.getRegularPrice());
        event.setRegularCapacity(dto.getRegularCapacity());
        event.setRegularRemaining(dto.getRegularCapacity());
        return event;
    }
}