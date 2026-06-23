package manager;

import model.ParkingSpot;

import java.util.List;

public class TwoWheelerParkingSpotManager extends ParkingSpotManager {
    public TwoWheelerParkingSpotManager(List<List<ParkingSpot>> parkingSpotList){
        super(parkingSpotList);
    }
}

