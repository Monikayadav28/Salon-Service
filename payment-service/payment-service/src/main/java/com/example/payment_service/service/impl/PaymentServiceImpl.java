package com.example.payment_service.service.impl;

import com.example.payment_service.domain.PaymentMethod;
import com.example.payment_service.domain.PaymentOrderStatus;
import com.example.payment_service.dto.BookingDTO;
import com.example.payment_service.dto.UserDTO;
import com.example.payment_service.entity.PaymentOrder;
import com.example.payment_service.reponse.PaymentLinkResponse;
import com.example.payment_service.repository.PaymentRepository;
import com.example.payment_service.service.PaymentService;
import com.razorpay.Payment;
import com.razorpay.PaymentLink;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.param.checkout.SessionCreateParams;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import com.stripe.model.checkout.Session;



@Service
public class PaymentServiceImpl implements PaymentService {


    @Autowired
    private PaymentRepository paymentRepository;

    @Value("${stripe.api.key}")
    private String stripeSecretKey;


    @Value(("${razorpay.api.secret}"))
    private String razorpayApiSecret;

    @Value("${razorpay.api.key}")
    private String razorApiKey;

    @Override
    public PaymentLinkResponse createOrder(UserDTO user, BookingDTO booking, PaymentMethod paymentMethod) throws RazorpayException, StripeException {

        Long amount = (long) booking.getTotalPrice();

        PaymentOrder order = new PaymentOrder();
        order.setAmount(amount);
        order.setPaymentMethod(paymentMethod);
        order.setBookingId(booking.getId());
        order.setSalonId(booking.getSalonId());
        order.setStatus(PaymentOrderStatus.PENDING);

        PaymentLinkResponse paymentLinkResponse = new PaymentLinkResponse();

        if (paymentMethod.equals(PaymentMethod.RAZORPAY)) {
            PaymentLink payment = createRazorpayPaymentLink(user, order.getAmount(), order.getId());

            String paymentUrl = payment.get("short_url");
            String paymentUrlId = payment.get("id");

            paymentLinkResponse.setPayment_link_url(paymentUrl);
            paymentLinkResponse.setGetPayment_link_id(paymentUrlId);

            // yaha link id set karo
            order.setPaymentLinkId(paymentUrlId);

        } else {
            String paymentUrl = createStripePaymentLink(user, order.getAmount(), order.getId());

            paymentLinkResponse.setPayment_link_url(paymentUrl);

            // Stripe ka sessionId ko paymentLinkId ke roop me store karna
            order.setPaymentLinkId(paymentUrl); // ya session.getId() use karo
        }

        // ab save karo jab link id set ho chuki ho
        paymentRepository.save(order);

        return paymentLinkResponse;
    }


    @Override
    public PaymentOrder getPaymentOrderById(Long id) throws Exception {

        PaymentOrder paymentOrder = paymentRepository.findById(id).orElse(null);

        if (paymentOrder==null){
            throw new Exception("payment order not found");

        }

        return paymentOrder;
    }

    @Override
    public PaymentOrder getPaymentOrderByPaymentID(String paymentId) throws Exception {

        return paymentRepository.findByPaymentLinkId(paymentId);
    }

    @Override
    public PaymentLink createRazorpayPaymentLink(UserDTO user, Long Amount, Long orderId) throws RazorpayException {


        Long amount = Amount*100;


        RazorpayClient razorpay = new RazorpayClient(razorApiKey,razorpayApiSecret);

        JSONObject paymentLinkRequest = new JSONObject();

        paymentLinkRequest.put("amount" , amount);
        paymentLinkRequest.put("currency" , "INR");


        JSONObject customer = new JSONObject();

        customer.put("name" , user.getFullname());
        customer.put("email" , user.getEmail());

        paymentLinkRequest.put("customer" , customer);

        JSONObject notify = new JSONObject();
        notify.put("email" , true);

        paymentLinkRequest.put("notify" , notify);


        paymentLinkRequest.put("reminder_enable" , true);

        paymentLinkRequest.put("callable_url" , "http://localhost:3000/payment-success/" +orderId);

        paymentLinkRequest.put("callback_method" , "get");

        return razorpay.paymentLink.create(paymentLinkRequest);




    }

    @Override
    public String createStripePaymentLink(UserDTO user, Long amount, Long orderId) throws StripeException {

        Stripe.apiKey=stripeSecretKey;

        SessionCreateParams params =  SessionCreateParams.builder()
                .addPaymentMethodType(SessionCreateParams.PaymentMethodType.CARD)
                .setMode(SessionCreateParams.Mode.PAYMENT)
                .setSuccessUrl("http://localhost:3000/payment-success/" +orderId)
                .setCancelUrl("http://localhost:3000/payment/cancel")
                .addLineItem(SessionCreateParams.LineItem.builder()
                        .setQuantity(1L)
                        .setPriceData(SessionCreateParams.LineItem.PriceData.builder()
                                .setCurrency("usd")
                                .setUnitAmount(amount*100)
                                .setProductData(SessionCreateParams
                                        .LineItem
                                        .PriceData
                                        .ProductData
                                        .builder().setName("salon appointment booking ") .build()

                                ).build()
                        ).build()
                        ).build();


        Session session = Session.create(params);
        return session.getUrl();
    }

    @Override
    public Boolean processedPayment(PaymentOrder paymentOrder, String paymentId, String paymentLinkId) throws RazorpayException {
        if (paymentOrder.getStatus().equals(PaymentOrderStatus.PENDING)){
            if (paymentOrder.getPaymentMethod().equals(PaymentMethod.RAZORPAY)){
                RazorpayClient razorpay = new RazorpayClient(razorApiKey , razorpayApiSecret);

                Payment payment = razorpay.payments.fetch(paymentId);
                Integer amount = payment.get("amount");
                String status = payment.get("status");

                if (status.equals("captured")){
                    //  produce
                    paymentOrder.setStatus(PaymentOrderStatus.SUCCESS);

                    paymentRepository.save(paymentOrder);

                    return true;
                }
                return  false;


                }else {
                paymentOrder.setStatus(PaymentOrderStatus.SUCCESS);

                paymentRepository.save(paymentOrder);

                return true;

            }
        }

        return false;

    }
}
