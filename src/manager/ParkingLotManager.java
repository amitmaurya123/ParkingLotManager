package manager;

import enums.PaymentStrategyType;
import enums.PaymentType;
import factory.ParkingSpotManagerFactory;
import factory.PaymentStrategyFactory;
import model.Gate;
import model.ParkingSpot;
import model.Ticket;
import model.Vehicle;
import model.payment.Payment;
import model.payment.strategy.PaymentStrategy;

import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.Map;

public class ParkingLotManager {
    private ParkingSpotManagerFactory parkingSpotManagerFactory;
    private PaymentStrategyFactory paymentStrategyFactory;

    public ParkingLotManager(ParkingSpotManagerFactory parkingSpotManagerFactory){
        this.parkingSpotManagerFactory = parkingSpotManagerFactory;
        paymentStrategyFactory = new PaymentStrategyFactory();
    }

    public Ticket parkVehicle(Vehicle vehicle, Gate entryGate){
        ParkingSpotManager parkingSpotManager = parkingSpotManagerFactory.getParkingSpotManager(vehicle.getVehicleType());
        ParkingSpot parkingSpot = parkingSpotManager.getParkingSpot();
        if(parkingSpot == null){
            return null;
        }
        parkingSpotManager.parkVehicleAtParkingSpot(vehicle,parkingSpot);
        Ticket ticket = new Ticket(vehicle,parkingSpot);
        return ticket;
    }

    public void unParkVehicle(Ticket ticket, PaymentType paymentType){
        Vehicle vehicle = ticket.getVehicle();
        ParkingSpotManager parkingSpotManager = parkingSpotManagerFactory.getParkingSpotManager(vehicle.getVehicleType());
        ParkingSpot parkingSpot = ticket.getParkingSpot();
        parkingSpotManager.unParkVehicleFromParkingSpot(parkingSpot);

        LocalTime exitTime = LocalTime.now().plusHours(5);

        long minutes = ChronoUnit.MINUTES.between(ticket.getEntryTime(),exitTime);
        System.out.println("Total duration of vehicle is " + minutes + " minutes");

        Map<PaymentStrategyType,Double> basePriceMap = parkingSpotManagerFactory.getBasePriceMap(vehicle.getVehicleType());

        Double basePrice = paymentStrategyFactory.getBasePrice(basePriceMap,minutes);
        PaymentStrategy paymentStrategy = paymentStrategyFactory.getPaymentStrategy(minutes);

        double totalCost = paymentStrategy.calculateTotalCost(basePrice,ticket.getEntryTime(),exitTime);
        Payment payment = new Payment(ticket,paymentType,totalCost);
        payment.doPayment();
    }

}
