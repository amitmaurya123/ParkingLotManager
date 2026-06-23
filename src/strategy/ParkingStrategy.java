package strategy;

import model.ParkingSpot;

import java.util.List;

public interface ParkingStrategy {
    public ParkingSpot findParkingSpot(List<List<ParkingSpot>> parkingSpotList);
}
