package com.example.payment_service.entity;


import com.example.payment_service.domain.PaymentMethod;
import com.example.payment_service.domain.PaymentOrderStatus;
import jakarta.persistence.*;
@Entity
public class PaymentOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id ;

    @Column(nullable = false)
    private PaymentOrderStatus status = PaymentOrderStatus.PENDING;

    @Column(nullable = false)
    private PaymentMethod paymentMethod;

    @Column(nullable = false)
    private String paymentLinkId;

    @Column(nullable = false)
    private Long bookingId;

    @Column(nullable = false)
    private Long salonId ;

    @Column(nullable = false)
    private Long amount;   // ✅ better to keep @Column(nullable = false)

    public PaymentOrder() {}

    @Override
    public String toString() {
        return "PaymentOrder{" +
                "id=" + id +
                ", status=" + status +
                ", paymentMethod=" + paymentMethod +
                ", paymentLinkId='" + paymentLinkId + '\'' +
                ", bookingId=" + bookingId +
                ", salonId=" + salonId +
                ", amount=" + amount +
                '}';
    }

    // constructor (amount bhi add kar lo agar zaroorat ho)
    public PaymentOrder(Long id, PaymentOrderStatus status, PaymentMethod paymentMethod,
                        String paymentLinkId, Long bookingId, Long salonId, Long amount) {
        this.id = id;
        this.status = status;
        this.paymentMethod = paymentMethod;
        this.paymentLinkId = paymentLinkId;
        this.bookingId = bookingId;
        this.salonId = salonId;
        this.amount = amount;
    }

    // getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public PaymentOrderStatus getStatus() { return status; }
    public void setStatus(PaymentOrderStatus status) { this.status = status; }

    public PaymentMethod getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(PaymentMethod paymentMethod) { this.paymentMethod = paymentMethod; }

    public String getPaymentLinkId() { return paymentLinkId; }
    public void setPaymentLinkId(String paymentLinkId) { this.paymentLinkId = paymentLinkId; }

    public Long getBookingId() { return bookingId; }
    public void setBookingId(Long bookingId) { this.bookingId = bookingId; }

    public Long getSalonId() { return salonId; }
    public void setSalonId(Long salonId) { this.salonId = salonId; }

    public Long getAmount() { return amount; }
    public void setAmount(Long amount) { this.amount = amount; }  // ✅ FIXED
}

