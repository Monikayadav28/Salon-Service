package com.example.payment_service.controller;

import com.example.payment_service.domain.PaymentMethod;
import com.example.payment_service.dto.BookingDTO;
import com.example.payment_service.dto.UserDTO;
import com.example.payment_service.entity.PaymentOrder;
import com.example.payment_service.reponse.PaymentLinkResponse;
import com.example.payment_service.service.PaymentService;
import com.razorpay.RazorpayException;
import com.stripe.exception.StripeException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payment")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;


    @PostMapping("/create")
    public ResponseEntity<PaymentLinkResponse> createPaymentLink(@RequestBody BookingDTO booking , @RequestParam PaymentMethod paymentMethod ) throws RazorpayException, StripeException {

        UserDTO user = new UserDTO();
        user.setFullname("mon");
        user.setEmail("monikayadav2801@gmail.com");
        user.setId(1L);

        PaymentLinkResponse res= paymentService.createOrder(user , booking , paymentMethod);

        return ResponseEntity.ok(res);

    }

    @PostMapping("/{paymentOrderId}")
    public ResponseEntity<PaymentOrder> getPaymentOrderById(@PathVariable Long paymentOrderId ) throws Exception {


        PaymentOrder res= paymentService.getPaymentOrderById(paymentOrderId );

        return ResponseEntity.ok(res);

    }




    @PatchMapping("/proceed")
    public ResponseEntity<Boolean> processedPayment(@RequestParam String paymentId, @RequestParam String paymentLinkId   ) throws Exception {


        PaymentOrder paymentOrder = paymentService.getPaymentOrderByPaymentID(paymentLinkId);

        Boolean res= paymentService.processedPayment(paymentOrder , paymentId , paymentLinkId );

        return ResponseEntity.ok(res);

    }





}
