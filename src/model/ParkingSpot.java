package model;

import enums.VehicleType;
import java.util.UUID;

public class ParkingSpot {
    private String id;
    private VehicleType vehicleType;
    private Vehicle vehicle;
    private int floor;

    public ParkingSpot(VehicleType vehicleType, int floor){
        this.id = UUID.randomUUID().toString().substring(0,6);
        this.vehicleType = vehicleType;
        this.vehicle = null;
        this.floor = floor;
    }

    public void parkVehicle(Vehicle vehicle){
        this.vehicle = vehicle;
    }

    public void unParkVehicle() {
        this.vehicle = null;
    }

    public boolean isAvailable(){
        return this.vehicle == null;
    }

    public int getFloor() {
        return floor;
    }
}
