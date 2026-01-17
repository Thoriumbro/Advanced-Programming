package vehicles;
import interfaces.*;                 
import exceptionhandling.*;

public class Car extends LandVehicle implements FuelConsumable_Interface, PassengerCarrier_Interface, Maintainable_Interface {
    private double fuelLevel = 0;
    private int passengerCapacity = 5;
    private int currentPassengers = 0;
    private boolean maintenanceNeeded = false;

    public Car(String id, String model, double maxSpeed, double currentMileage, int numWheels) throws InvalidOperationException {
        super(id, model, maxSpeed, currentMileage, numWheels);
    }

    @Override
    public void move(double distance) throws InvalidOperationException{

        if (distance < 0){
            throw new InvalidOperationException("Please enter a valid distance!");
        }

        try {
            consumeFuel(distance);
        } catch (InsufficientFuelException e) {
            System.out.println(e.getMessage());
            return;
        }

        double newMileage = getCurrentMileage() + distance;
        setCurrentMileage(newMileage);
        
        System.out.println(getModel() + " driving on road for " + distance + " km");
        System.out.println("New mileage: " + newMileage + " km");

        if (newMileage > 10000) {
                maintenanceNeeded = true;
        }
    }


    @Override
    public double calculateFuelEfficiency() {
        return 15.0; 
    }

    @Override
    public void refuel(double amount) throws InvalidOperationException{
        if (amount <= 0) {
            throw new InvalidOperationException("Please enter a valid amount for refueling");
        }

        fuelLevel = fuelLevel + amount;
        System.out.println("Refueled: " + amount + " liters, current fuel: " + fuelLevel);
    }

    @Override
    public double getFuelLevel(){
        return fuelLevel;
    }

    @Override
    public double consumeFuel(double distance) throws InsufficientFuelException {
        double needed = distance / calculateFuelEfficiency();

        if (fuelLevel < needed) {
            throw new InsufficientFuelException("Not enough fuel for the trip. You need to refuel the vehicle!");
        }

        fuelLevel -= needed;
        return needed;
    }

    @Override
    public void boardPassengers(int count) throws OverloadException {
        if (currentPassengers + count > passengerCapacity) {
            throw new OverloadException("Not enough space in the vehicle for " + count +" passengers");
        }

        currentPassengers += count;
        System.out.println("Boarded " + count + " passengers, current: " + currentPassengers);
    }

    @Override
    public void disembarkPassengers(int count) throws InvalidOperationException {
        if (count > currentPassengers) {
            throw new InvalidOperationException("There are only " + currentPassengers + " in the vehicle. You can not disembark passengers more than that!");
        }

        currentPassengers -= count;
        System.out.println("Disembarked " + count + " passengers, current: " + currentPassengers);
    }

    @Override
    public int getPassengerCapacity() {
        return passengerCapacity;
    }

    @Override
    public int getCurrentPassengers() {
        return currentPassengers;
    }

    @Override
    public void scheduleMaintenance(){
        maintenanceNeeded = true;
        System.out.println("Maintenance scheduled.");
    }

    @Override
    public boolean needsMaintenance() {
        return maintenanceNeeded;
    }

    @Override
    public void performMaintenance() {
        maintenanceNeeded = false;
        System.out.println("Maintenance performed successfully.");
    }

    public double getfuelLevel(){
        return this.fuelLevel;
    }

    public void setNeedsMaintenance(boolean needsMaintenance) { 
        this.maintenanceNeeded = needsMaintenance; 
    }
}
