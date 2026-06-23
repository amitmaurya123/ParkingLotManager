package factory;

import enums.PaymentStrategyType;
import enums.VehicleType;
import model.ParkingSpot;
import manager.ParkingSpotManager;

import java.util.List;
import java.util.Map;

public class ParkingSpotManagerFactory {
    private List<List<ParkingSpot>> twoWheelerparkingSpotList;
    private List<List<ParkingSpot>> fourWheelerparkingSpotList;
    private Map<PaymentStrategyType,Double> twoWheelerBasePriceMap;
    private Map<PaymentStrategyType,Double> fourWheelerBasePriceMap;

    public ParkingSpotManagerFactory(List<List<ParkingSpot>> twoWheelerparkingSpotList,List<List<ParkingSpot>> fourWheelerparkingSpotList,
                                     Map<PaymentStrategyType,Double> twoWheelerBasePriceMap,Map<PaymentStrategyType,Double> fourWheelerBasePriceMap) {
        this.twoWheelerparkingSpotList = twoWheelerparkingSpotList;
        this.fourWheelerparkingSpotList = fourWheelerparkingSpotList;
        this.twoWheelerBasePriceMap = twoWheelerBasePriceMap;
        this.fourWheelerBasePriceMap = fourWheelerBasePriceMap;
    }

    public ParkingSpotManager getParkingSpotManager(VehicleType vehicleType){
        if(VehicleType.TWO_WHEELER.equals(vehicleType)) {
            return new ParkingSpotManager(twoWheelerparkingSpotList);
        }
        else if(VehicleType.FOUR_WHEELER.equals(vehicleType)){
            return new ParkingSpotManager(fourWheelerparkingSpotList);
        }
        return null;
    }

    public Map<PaymentStrategyType,Double> getBasePriceMap(VehicleType vehicleType){
        if(VehicleType.TWO_WHEELER.equals(vehicleType)) {
            return twoWheelerBasePriceMap;
        }
        return fourWheelerBasePriceMap;
    }

}
