import enums.GateType;
import enums.PaymentStrategyType;
import enums.PaymentType;
import enums.VehicleType;
import factory.ParkingSpotManagerFactory;
import manager.ParkingLotManager;
import model.Gate;
import model.ParkingSpot;
import model.Ticket;
import model.Vehicle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Gate entryGate = new Gate(1, GateType.ENTRY);
        Gate exitGate = new Gate(2,GateType.EXIT);

        List<List<ParkingSpot>> twoWheelerParkingSpotList = new ArrayList<>();
        List<List<ParkingSpot>> fourWheelerParkingSpotList = new ArrayList<>();

        ParkingSpot parkingSpot1 = new ParkingSpot(VehicleType.TWO_WHEELER,0);
        ParkingSpot parkingSpot2 = new ParkingSpot(VehicleType.FOUR_WHEELER,0);
        ParkingSpot parkingSpot3 = new ParkingSpot(VehicleType.TWO_WHEELER,1);
        ParkingSpot parkingSpot4 = new ParkingSpot(VehicleType.FOUR_WHEELER,1);
        List<ParkingSpot> groudFloorTwoWheelerParkings = new ArrayList<ParkingSpot>(List.of(parkingSpot1));
        List<ParkingSpot> firstFloorTwoWheelerParkings = new ArrayList<ParkingSpot>(List.of(parkingSpot3));
        List<ParkingSpot> groudFloorFourWheelerParkings = new ArrayList<ParkingSpot>(List.of(parkingSpot2));
        List<ParkingSpot> firstFloorFourWheelerParkings = new ArrayList<ParkingSpot>(List.of(parkingSpot4));

        twoWheelerParkingSpotList.add(groudFloorTwoWheelerParkings);
        twoWheelerParkingSpotList.add(firstFloorTwoWheelerParkings);
        fourWheelerParkingSpotList.add(groudFloorFourWheelerParkings);
        fourWheelerParkingSpotList.add(firstFloorFourWheelerParkings);

        Vehicle bullet = new Vehicle("UP53FK0612", VehicleType.TWO_WHEELER);
        Vehicle xuv = new Vehicle("Sachin123", VehicleType.FOUR_WHEELER);

        Map<PaymentStrategyType,Double> twoWheelerBasePriceMap = new HashMap<>();
        twoWheelerBasePriceMap.put(PaymentStrategyType.MINUTE, 1.0);
        twoWheelerBasePriceMap.put(PaymentStrategyType.HOUR, 40.0);

        Map<PaymentStrategyType,Double> fourWheelerBasePriceMap = new HashMap<>();
        fourWheelerBasePriceMap.put(PaymentStrategyType.MINUTE, 2.0);
        fourWheelerBasePriceMap.put(PaymentStrategyType.HOUR, 70.0);

        ParkingSpotManagerFactory parkingSpotManagerFactory = new ParkingSpotManagerFactory(twoWheelerParkingSpotList,
                fourWheelerParkingSpotList,twoWheelerBasePriceMap,fourWheelerBasePriceMap);
        ParkingLotManager parkingLotManager = new ParkingLotManager(parkingSpotManagerFactory);

        Ticket ticket = parkingLotManager.parkVehicle(bullet, entryGate);

        if(ticket != null){
            System.out.println("Vehicle " + bullet.getVehicleNo() + " is parked, ticket id: " + ticket.getTicketId());
            parkingLotManager.unParkVehicle(ticket,PaymentType.UPI);
        }
        else{
            System.out.println("Oops parking is currently full!!");
        }
        Ticket ticket2 = parkingLotManager.parkVehicle(bullet,entryGate);
        if(ticket2 != null){
            System.out.println("Vehicle " + bullet.getVehicleNo() + " is parked, ticket id: " + ticket.getTicketId());
            parkingLotManager.unParkVehicle(ticket,PaymentType.UPI);
        }
        else{
            System.out.println("Oops parking is currently full!!");
        }




    }
}