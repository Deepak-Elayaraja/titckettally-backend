package com.example.demo.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class EventDTO {

    private Long id;

    @NotBlank(message = "Title is required")
    private String title;

    @NotBlank(message = "Venue is required")
    private String venue;

    @NotNull(message = "Start time is required")
    @Future(message = "Start time must be in the future")
    private LocalDateTime startTime;

    @NotBlank(message = "Status is required")
    private String status;

    // VIP tier fields
    private Double vipPrice;
    private Integer vipCapacity;
    private Integer vipRemaining;

    // Regular tier fields
    private Double regularPrice;
    private Integer regularCapacity;
    private Integer regularRemaining;

    public EventDTO() {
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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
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
