package com.example.payment_service.service;

import com.example.payment_service.domain.PaymentMethod;
import com.example.payment_service.dto.BookingDTO;
import com.example.payment_service.dto.UserDTO;
import com.example.payment_service.entity.PaymentOrder;
import com.example.payment_service.reponse.PaymentLinkResponse;
import com.razorpay.PaymentLink;
import com.razorpay.RazorpayException;
import com.stripe.exception.StripeException;

public interface PaymentService {

    PaymentLinkResponse createOrder(UserDTO userDTO , BookingDTO booking , PaymentMethod paymentMethod) throws RazorpayException, StripeException;

    PaymentOrder getPaymentOrderById(Long id ) throws Exception;

    PaymentOrder getPaymentOrderByPaymentID(String paymentId) throws Exception;

    PaymentLink createRazorpayPaymentLink(UserDTO user , Long amount , Long orderId) throws RazorpayException;

    String createStripePaymentLink(UserDTO user , Long amount , Long orderId) throws StripeException;


    Boolean processedPayment (PaymentOrder paymentOrder , String paymentId , String paymentLinkId ) throws RazorpayException;
}
