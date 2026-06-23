package model.payment.strategy;

import java.time.LocalTime;
import java.time.temporal.ChronoUnit;

public class DefaultPaymentStrategy implements PaymentStrategy{

    @Override
    public double calculateTotalCost(Double basePrice, LocalTime entryTime, LocalTime exitTime) {
        long hours = ChronoUnit.HOURS.between(entryTime, exitTime);
        double finalAmount =  basePrice * hours;
        System.out.println("BasePrice: " + basePrice + ", timeDiff: " + ChronoUnit.MINUTES.between(entryTime,exitTime) + ", finalAmount: " + finalAmount);
        return finalAmount;
    }
}
