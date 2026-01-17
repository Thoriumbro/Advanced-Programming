package vehicles;
import interfaces.*;                 
import exceptionhandling.*;

public class Airplane extends AirVehicle implements FuelConsumable_Interface, PassengerCarrier_Interface,
CargoCarrier_Interface, Maintainable_Interface{

    private double fuelLevel = 0;
    private int passengerCapacity = 200;
    private int currentPassengers = 0;
    private double cargoCapacity = 10000;
    private double currentCargo = 0;
    private boolean maintenanceNeeded = false;

    public Airplane(String id, String model, double maxSpeed, double currentMileage, double maxAltitude) throws InvalidOperationException {
        super(id, model, maxSpeed, currentMileage, maxAltitude);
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
        
        System.out.println(getModel() + " flying in the air at the height " + getMaxAltitude() + " m with " + currentPassengers + " passengers &" + currentCargo + " kg of cargo");
        System.out.println("New mileage: " + newMileage + " km");

        if (newMileage > 10000) {
                maintenanceNeeded = true;
        }
    }

    @Override
    public double calculateFuelEfficiency() {
        return 5.0; 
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
    public void loadCargo(double weight) throws OverloadException{
        if (weight + currentCargo > cargoCapacity) {
            throw new OverloadException("Cannot load more Cargo as current cargo weighs" + currentCargo + " kgs and total cargo weight should be " + cargoCapacity + " kgs." );
        }

        currentCargo += weight;
        System.out.println("Weight added " + weight + " Total current weight: " + currentCargo);
    }

    @Override
    public void unloadCargo(double weight) throws InvalidOperationException{
        if (weight > currentCargo) {
            throw new InvalidOperationException("Cannot unload " + weight + " kgs. Current cargo is only " + currentCargo + " kgs.");
        }

        currentCargo -= weight;
        System.out.println("Weight removed " + weight + " Total current weight: " + currentCargo);
    }

    @Override
    public double getCargoCapacity() {
        return cargoCapacity;
    }

    @Override
    public double getCurrentCargo() {
        return currentCargo;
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
