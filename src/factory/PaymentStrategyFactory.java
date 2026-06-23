package factory;

import enums.PaymentStrategyType;
import model.payment.strategy.DefaultPaymentStrategy;
import model.payment.strategy.MinuteBasedStrategy;
import model.payment.strategy.PaymentStrategy;

import java.util.Map;

public class PaymentStrategyFactory {
    public PaymentStrategy getPaymentStrategy(long minuteDiff){
        if(minuteDiff >= 60){
            return new MinuteBasedStrategy();
        }
        else{
            return new DefaultPaymentStrategy();
        }
    }

    public Double getBasePrice(Map<PaymentStrategyType, Double> basePriceMap, long minuteDiff){
        if(minuteDiff >= 60){
            return basePriceMap.get(PaymentStrategyType.MINUTE);
        }
        else{
            return basePriceMap.get(PaymentStrategyType.HOUR);
        }
    }
}
