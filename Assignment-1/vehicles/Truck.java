package vehicles;
import interfaces.*;                 
import exceptionhandling.*;

public class Truck extends LandVehicle implements FuelConsumable_Interface, CargoCarrier_Interface, Maintainable_Interface{
    private double fuelLevel = 0;
    private double cargoCapacity = 5000;
    private double currentCargo = 0;
    private boolean maintenanceNeeded = false;

    public Truck(String id, String model, double maxSpeed, double currentMileage, int numWheels) throws InvalidOperationException {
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
        
        System.out.println(getModel() + " hauling cargo for " + distance + " km...");
        System.out.println("New mileage: " + newMileage + " km");

        if (newMileage > 10000) {
                maintenanceNeeded = true;
        }
    }



    @Override
    public double calculateFuelEfficiency() {
        double baseEfficiency = 8.0; 
        if (currentCargo > 0.5 * cargoCapacity) {
            return baseEfficiency * 0.9; 
        }
        return baseEfficiency;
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
