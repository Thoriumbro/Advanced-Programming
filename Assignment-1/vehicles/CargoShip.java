package vehicles;
import interfaces.*;                 
import exceptionhandling.*;

public class CargoShip extends WaterVehicle implements CargoCarrier_Interface, Maintainable_Interface, FuelConsumable_Interface {

    private double fuelLevel = 0;
    private double cargoCapacity = 50000;
    private double currentCargo = 0;
    private boolean maintenanceNeeded = false;

    public CargoShip(String id, String model, double maxSpeed, double currentMileage, boolean hasSail) throws InvalidOperationException {
      super(id, model, maxSpeed, currentMileage, hasSail);
    }

    @Override
    public void move(double distance) throws InvalidOperationException{

        if (distance <= 0) {
            throw new InvalidOperationException("Distance must be greater than zero.");
        }

        if (!gethasSail()) { 
            try {
                consumeFuel(distance);
            } catch (InsufficientFuelException e) {
                System.out.println(e.getMessage());
                return;
            }
        }

        double newMileage = getCurrentMileage() + distance;
        setCurrentMileage(newMileage);

        System.out.println(getModel() + " sailing with cargo for " + distance + " km...");
        System.out.println("New mileage: " + newMileage + " km");

        if (newMileage > 10000) { 
            maintenanceNeeded = true;
        }
    }

    @Override
    public double calculateFuelEfficiency() {
        if(gethasSail()){
            return 0.0;
        }
        else{
            return 4.0;
        }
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
