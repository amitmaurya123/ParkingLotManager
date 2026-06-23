package manager;

import model.ParkingSpot;
import model.Vehicle;
import strategy.NearToEntryGateParkingStrategy;
import strategy.ParkingStrategy;

import java.util.List;

public class ParkingSpotManager {
    private List<List<ParkingSpot>> parkingSpotList;
    private ParkingStrategy parkingStrategy;

    public ParkingSpotManager(List<List<ParkingSpot>> parkingSpotList){
        this.parkingSpotList = parkingSpotList;
        this.parkingStrategy = new NearToEntryGateParkingStrategy();
    }

    public void setParkingStrategy(ParkingStrategy parkingStrategy) {
        this.parkingStrategy = parkingStrategy;
    }

    public void addParkingSpot(ParkingSpot parkingSpot){
        parkingSpotList.get(parkingSpot.getFloor()).add(parkingSpot);
    }

    public void removeParkingSpot(ParkingSpot parkingSpot){
        parkingSpotList.get(parkingSpot.getFloor()).remove(parkingSpot);
    }

    public ParkingSpot getParkingSpot(){
        return parkingStrategy.findParkingSpot(parkingSpotList);
    }

    public void parkVehicleAtParkingSpot(Vehicle vehicle, ParkingSpot parkingSpot){
        parkingSpot.parkVehicle(vehicle);
    }

    public void unParkVehicleFromParkingSpot(ParkingSpot parkingSpot){
        parkingSpot.unParkVehicle();
    }
}

