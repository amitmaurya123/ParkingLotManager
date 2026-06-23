package model.payment;

import enums.PaymentStatus;
import enums.PaymentType;
import model.Ticket;

import java.util.UUID;

public class Payment {
    private String paymentId;
    private Ticket ticket;
    private PaymentStatus paymentStatus;
    private PaymentType paymentType;
    private Double totalAmount;

    public Payment(Ticket ticket, PaymentType paymentType, Double totalAmount){
        this.paymentId = UUID.randomUUID().toString();
        this.ticket = ticket;
        this.paymentStatus = PaymentStatus.INITIATED;
        this.paymentType = paymentType;
        this.totalAmount = totalAmount;
    }

    public String getPaymentId() {
        return paymentId;
    }

    public Ticket getTicket() {
        return ticket;
    }

    public PaymentStatus getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(PaymentStatus paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public PaymentType getPaymentType() {
        return paymentType;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }

    public boolean doPayment(){
        System.out.println("Payment Done of amount: " + this.totalAmount);
        this.paymentStatus = PaymentStatus.COMPLETED;
        return true;
    }
}
