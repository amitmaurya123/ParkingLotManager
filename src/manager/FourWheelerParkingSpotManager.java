package manager;

import model.ParkingSpot;

import java.util.List;

public class FourWheelerParkingSpotManager extends ParkingSpotManager {
    public FourWheelerParkingSpotManager(List<List<ParkingSpot>> parkingSpotList){
        super(parkingSpotList);
    }
}
