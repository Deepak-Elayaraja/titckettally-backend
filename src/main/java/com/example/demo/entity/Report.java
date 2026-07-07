package com.example.demo.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
// import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

@Entity
@Table(name = "reports")
public class Report {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

   @NotBlank(message = "Report name is required")
    private String name;

    @NotBlank(message = "Report type is required")
    private String reportType;

    @NotBlank(message = "Content is required")
    @Column(columnDefinition = "TEXT")
    private String content;

    private LocalDateTime generatedAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "event_id")
    private Event event;


    private String type;

    public Report() 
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

    public LocalDateTime getGeneratedAt() 
    { 
        return generatedAt; 
    }
    public void setGeneratedAt(LocalDateTime generatedAt) 
    { 
        this.generatedAt = generatedAt; 
    }

    public String getReportType() 
    { 
        return reportType; 
    }
    public void setReportType(String reportType) 
    { 
        this.reportType = reportType; 
    }

    public String getContent() 
    { 
        return content; 
    }
    public void setContent(String content) 
    { 
        this.content = content; 
    }

    public Event getEvent() 
    { 
        return event; 
    }
    public void setEvent(Event event) 
    { 
        this.event = event; 
    }

    public String getName() 
    { 
        return name; 
    }
    public void setName(String name) 
    { 
        this.name = name; 
    }

    public String getType() 
    { 
        return type; 
    }
    public void setType(String type) 
    { 
        this.type = type; 
    }
}
