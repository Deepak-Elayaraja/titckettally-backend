package com.example.demo.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;

@Entity
@Table(name = "gate_logs")
public class GateLog {

    public enum ScanResult {
        GRANTED, DENIED, ALREADY_USED
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime scanTime;

    @NotBlank
    private String gateId;

    private String status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ticket_id")
    private Ticket ticket;

    public GateLog() 
    {

    }

    public Long getId() 
    { 
        return id; 
    }
    public void setId(Long id) 
    { 
        this.id = id; 
    }

    public LocalDateTime getScanTime() 
    { 
        return scanTime; 
    }
    public void setScanTime(LocalDateTime scanTime) 
    { 
        this.scanTime = scanTime; 
    }

    public String getGateId() 
    { 
        return gateId; 
    }
    public void setGateId(String gateId) 
    { 
        this.gateId = gateId; 
    }

    public String getStatus() 
    { 
        return status; 
    }
    public void setStatus(String status) 
    { 
        this.status = status; 
    }

    public Ticket getTicket() 
    { 
        return ticket; 
    }
    public void setTicket(Ticket ticket) 
    { 
        this.ticket = ticket; 
    }
}
