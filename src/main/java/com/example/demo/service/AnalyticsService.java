package com.example.demo.service;

import com.example.demo.repository.EventRepository;
import com.example.demo.repository.SystemUserRepository;
import com.example.demo.repository.TicketRepository;
import com.example.demo.repository.GateLogRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class AnalyticsService {

    private final EventRepository eventRepository;
    private final SystemUserRepository userRepository;
    private final TicketRepository ticketRepository;
    private final GateLogRepository gateLogRepository;

    public AnalyticsService(EventRepository eventRepository,SystemUserRepository userRepository,TicketRepository ticketRepository,GateLogRepository gateLogRepository) {
        this.eventRepository = eventRepository;
        this.userRepository = userRepository;
        this.ticketRepository = ticketRepository;
        this.gateLogRepository = gateLogRepository;
    }

    public Map<String, Object> getSystemStats() {
        Map<String, Object> status = new HashMap<>();
        status.put("totalEvents", eventRepository.count());
        status.put("totalUsers", userRepository.count());
        status.put("totalTickets", ticketRepository.count());
        status.put("totalGateLogs", gateLogRepository.count());
        return status;
    }
}
