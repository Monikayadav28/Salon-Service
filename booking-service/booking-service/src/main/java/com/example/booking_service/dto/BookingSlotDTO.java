package com.example.booking_service.dto;

import lombok.Data;

import java.time.LocalDateTime;

public class BookingSlotDTO {
    private LocalDateTime startTime ;

    private LocalDateTime endTime ;

    public BookingSlotDTO() {

    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    public BookingSlotDTO(LocalDateTime startTime, LocalDateTime endTime) {
        this.startTime = startTime;
        this.endTime = endTime;
    }

    @Override
    public String toString() {
        return "BookingSlotDTO{" +
                "startTime=" + startTime +
                ", endTime=" + endTime +
                '}';
    }
}
