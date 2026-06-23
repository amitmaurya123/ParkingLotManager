package model.payment.strategy;

import java.time.LocalTime;
import java.time.temporal.ChronoUnit;

public class MinuteBasedStrategy implements PaymentStrategy{

    @Override
    public double calculateTotalCost(Double basePrice, LocalTime entryTime, LocalTime exitTime) {
        long minutes = ChronoUnit.MINUTES.between(entryTime, exitTime);
        return basePrice * minutes;
    }
}
