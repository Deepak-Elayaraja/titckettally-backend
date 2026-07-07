package com.example.demo.service;

import com.example.demo.entity.GateLog;
import com.example.demo.entity.Ticket;
import com.example.demo.repository.GateLogRepository;
import com.example.demo.repository.TicketRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class GateControlService {

    private final TicketRepository ticketRepository;
    private final GateLogRepository gateLogRepository;


    public GateControlService(TicketRepository ticketRepository,GateLogRepository gateLogRepository) {
        this.ticketRepository = ticketRepository;
        this.gateLogRepository = gateLogRepository;
    }

    public GateLog.ScanResult processEntry(String serialNumber, Long controllerId) {
        Optional<Ticket> ticketOpt = ticketRepository.findBySerialNumber(serialNumber);

        GateLog log = new GateLog();
        log.setScanTime(LocalDateTime.now());
        log.setGateId("GATE-" + controllerId);

        if (ticketOpt.isEmpty()) {
            log.setStatus(GateLog.ScanResult.DENIED.name());
            gateLogRepository.save(log);
            return GateLog.ScanResult.DENIED;
        }

        Ticket ticket = ticketOpt.get();
        List<GateLog> previousLogs = gateLogRepository.findByTicket_Id(ticket.getId());

        boolean alreadyUsed = previousLogs.stream().anyMatch(l -> GateLog.ScanResult.GRANTED.name().equals(l.getStatus()));

        if (alreadyUsed) {
            log.setTicket(ticket);
            log.setStatus(GateLog.ScanResult.ALREADY_USED.name());
            gateLogRepository.save(log);
            return GateLog.ScanResult.ALREADY_USED;
        }

        log.setTicket(ticket);
        log.setStatus(GateLog.ScanResult.GRANTED.name());
        gateLogRepository.save(log);
        return GateLog.ScanResult.GRANTED;
    }
}
