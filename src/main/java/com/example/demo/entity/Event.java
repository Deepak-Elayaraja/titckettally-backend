package com.example.demo.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDateTime;

@Entity
@Table(name = "events")
public class Event {

    public enum EventStatus {
        PUBLISHED, DRAFT, CANCELLED
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Title is required")
    private String title;

    @NotBlank(message = "Venue is required")
    private String venue;

    @NotNull(message = "Start time is required")
    private LocalDateTime startTime;

    @NotNull(message = "Status is required")
    @Enumerated(EnumType.STRING)
    private EventStatus status;

    // VIP tier fields
    @Positive(message = "VIP price must be greater than 0")
    private Double vipPrice;

    @Min(value = 0, message = "VIP capacity cannot be negative")
    private Integer vipCapacity;

    @Min(value = 0, message = "VIP remaining cannot be negative")
    private Integer vipRemaining;

    // Regular tier fields
    @Positive(message = "Regular price must be greater than 0")
    private Double regularPrice;

    @Min(value = 0, message = "Regular capacity cannot be negative")
    private Integer regularCapacity;

    @Min(value = 0, message = "Regular remaining cannot be negative")
    private Integer regularRemaining;

    public Event() {
    }

    public Event(Long id, String title, String venue, LocalDateTime startTime, EventStatus status,
                 Double vipPrice, Integer vipCapacity, Integer vipRemaining,
                 Double regularPrice, Integer regularCapacity, Integer regularRemaining) {
        this.id = id;
        this.title = title;
        this.venue = venue;
        this.startTime = startTime;
        this.status = status;
        this.vipPrice = vipPrice;
        this.vipCapacity = vipCapacity;
        this.vipRemaining = vipRemaining;
        this.regularPrice = regularPrice;
        this.regularCapacity = regularCapacity;
        this.regularRemaining = regularRemaining;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getVenue() {
        return venue;
    }

    public void setVenue(String venue) {
        this.venue = venue;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public EventStatus getStatus() {
        return status;
    }

    public void setStatus(EventStatus status) {
        this.status = status;
    }

    public Double getVipPrice() {
        return vipPrice;
    }

    public void setVipPrice(Double vipPrice) {
        this.vipPrice = vipPrice;
    }

    public Integer getVipCapacity() {
        return vipCapacity;
    }

    public void setVipCapacity(Integer vipCapacity) {
        this.vipCapacity = vipCapacity;
    }

    public Integer getVipRemaining() {
        return vipRemaining;
    }

    public void setVipRemaining(Integer vipRemaining) {
        this.vipRemaining = vipRemaining;
    }

    public Double getRegularPrice() {
        return regularPrice;
    }

    public void setRegularPrice(Double regularPrice) {
        this.regularPrice = regularPrice;
    }

    public Integer getRegularCapacity() {
        return regularCapacity;
    }

    public void setRegularCapacity(Integer regularCapacity) {
        this.regularCapacity = regularCapacity;
    }

    public Integer getRegularRemaining() {
        return regularRemaining;
    }

    public void setRegularRemaining(Integer regularRemaining) {
        this.regularRemaining = regularRemaining;
    }
}
