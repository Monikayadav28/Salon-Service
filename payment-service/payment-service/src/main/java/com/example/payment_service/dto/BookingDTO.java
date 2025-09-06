package com.example.payment_service.dto;



import java.time.LocalDateTime;
import java.util.Set;


public class BookingDTO {
    private Long id ;

    private Long salonId;

    private Long  customerId ;

    private LocalDateTime startTime;

    private LocalDateTime endTime ;


    private Set<Long> serviceIds;

    private int totalPrice;



    public BookingDTO() {

    }

    @Override
    public String toString() {
        return "BookingDTO{" +
                "id=" + id +
                ", salonId=" + salonId +
                ", customerId=" + customerId +
                ", startTime=" + startTime +
                ", endTime=" + endTime +
                ", serviceIds=" + serviceIds +
                ", totalPrice=" + totalPrice +

                ", totalServices=" + totalServices +
                '}';
    }

    private int totalServices;

    public BookingDTO(Long id, Long salonId, Long customerId, LocalDateTime startTime, LocalDateTime endTime, Set<Long> serviceIds, int totalPrice,  int totalServices) {
        this.id = id;
        this.salonId = salonId;
        this.customerId = customerId;
        this.startTime = startTime;
        this.endTime = endTime;
        this.serviceIds = serviceIds;
        this.totalPrice = (int) totalPrice;

        this.totalServices = totalServices;
    }

    public Long getId() {
        return id;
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
        return Math.toIntExact(totalPrice);
    }

    public void setTotalPrice(int totalPrice) {
        this.totalPrice = (int) totalPrice;
    }




    public int getTotalServices() {
        return totalServices;
    }

    public void setTotalServices(int totalServices) {
        this.totalServices = totalServices;
    }
}
