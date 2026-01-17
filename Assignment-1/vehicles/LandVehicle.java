package vehicles;                 
import exceptionhandling.*;

public abstract class LandVehicle extends Vehicle {
    private int numWheels;

    public LandVehicle (String id, String model, double maxSpeed, double currentMileage, int numWheels) throws InvalidOperationException {
        super(id, model, maxSpeed, currentMileage);
        this.numWheels = numWheels;
    }

    public int getWheels(){
        return this.numWheels;
    }

    @Override
    public double estimateJourneyTime(double distance) {
        double baseTime = distance / getMaxSpeed();
        return baseTime * 1.1;
    }
}
