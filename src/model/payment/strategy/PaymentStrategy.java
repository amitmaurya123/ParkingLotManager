package model.payment.strategy;

import java.time.LocalTime;

public interface PaymentStrategy {
    public double calculateTotalCost(Double basePrice, LocalTime entryTime, LocalTime exitTime);
}
