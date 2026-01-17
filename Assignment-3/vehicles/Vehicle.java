package vehicles;              
import exceptionhandling.*;

public abstract class Vehicle implements Comparable<Vehicle> {
    private String id;
    private String model;
    private double maxSpeed;
    private double currentMileage;

    public Vehicle (String id, String model, double maxSpeed, double currentMileage) throws InvalidOperationException {
        if (id == null || id.isBlank()) {
            throw new InvalidOperationException("Please Enter Vehicle ID");
        }
        this.id = id;
        this.model = model;
        this.maxSpeed = maxSpeed;
        this.currentMileage = currentMileage;
    }

    public abstract void move(double distance) throws InvalidOperationException;
    public abstract double calculateFuelEfficiency();
    public abstract double estimateJourneyTime(double distance);

    public void displayInfo(){
        System.out.println("Vehicle ID: " + this.id + " Model: " + this.model + " Max Speed: " + this.maxSpeed + " Current Mileage: " + this.currentMileage);
    }

    public String getId(){
        return this.id;
    }

    public String getModel(){
        return this.model;
    }

    public double getMaxSpeed(){
        return this.maxSpeed;
    }

    public double getCurrentMileage(){
        return this.currentMileage;
    }

    public void setCurrentMileage(double mileage) {
        this.currentMileage = mileage;
    }

    @Override
    public int compareTo(Vehicle other) {
        return Double.compare(this.calculateFuelEfficiency(), other.calculateFuelEfficiency());
    }
}

