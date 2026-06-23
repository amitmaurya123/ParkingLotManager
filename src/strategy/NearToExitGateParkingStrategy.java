package strategy;

import model.ParkingSpot;

import java.util.List;

public class NearToExitGateParkingStrategy implements ParkingStrategy {

    @Override
    public ParkingSpot findParkingSpot(List<List<ParkingSpot>> parkingSpotList) {
        return parkingSpotList.get(parkingSpotList.size()-1).stream().
                filter(parkingSpot -> parkingSpot.isAvailable())
                .findFirst()
                .orElse(null);
    }
}
