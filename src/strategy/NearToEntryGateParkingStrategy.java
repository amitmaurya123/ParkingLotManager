package strategy;

import model.ParkingSpot;

import java.util.List;

public class NearToEntryGateParkingStrategy implements ParkingStrategy {

    @Override
    public ParkingSpot findParkingSpot(List<List<ParkingSpot>> parkingSpotList) {
        return parkingSpotList.get(0).stream()
                .filter(ParkingSpot::isAvailable)
                .findFirst()
                .orElse(null);
    }
}
