package com.example.booking_service.entity;

import com.example.booking_service.domain.BookingStatus;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Set;

@Entity

public class Booking {

    @Id
    @GeneratedValue(strategy =  GenerationType.AUTO)
    private Long id ;

    private Long salonId;

    public Long getId() {
        return id;
    }

    public Booking() {
        super();
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }


    @Override
    public String toString() {
        return "Booking{" +
                "id=" + id +
                ", salonId=" + salonId +
                ", customerId=" + customerId +
                ", startTime=" + startTime +
                ", endTime=" + endTime +
                ", serviceIds=" + serviceIds +
                ", totalPrice=" + totalPrice +
                ", status=" + status +
                ", totalServices=" + totalServices +
                '}';
    }

    public Booking(Long id, Long salonId, Long customerId, LocalDateTime startTime, LocalDateTime endTime, Set<Long> serviceIds, int totalPrice, BookingStatus status, int totalServices) {
        this.id = id;
        this.salonId = salonId;
        this.customerId = customerId;
        this.startTime = startTime;
        this.endTime = endTime;
        this.serviceIds = serviceIds;
        this.totalPrice = totalPrice;
        this.status = status;
        this.totalServices = totalServices;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getSalonId() {
        return salonId;
    }

    public void setSalonId(Long salonId) {
        this.salonId = salonId;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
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

    public Set<Long> getServiceIds() {
        return serviceIds;
    }

    public void setServiceIds(Set<Long> serviceIds) {
        this.serviceIds = serviceIds;
    }

    public int getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(int totalPrice) {
        this.totalPrice = totalPrice;
    }

    public BookingStatus getStatus() {
        return status;
    }

    public void setStatus(BookingStatus status) {
        this.status = status;
    }

    public int getTotalServices() {
        return totalServices;
    }

    public void setTotalServices(int totalServices) {
        this.totalServices = totalServices;
    }

    private Long  customerId ;

    private LocalDateTime startTime;

    private LocalDateTime endTime ;

    @ElementCollection(fetch = FetchType.EAGER)
    private Set<Long> serviceIds;


    private int totalPrice;

    private BookingStatus  status = BookingStatus.PENDING ;

    private int totalServices;


}
