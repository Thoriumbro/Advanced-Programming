package interfaces;
import exceptionhandling.*;

import exceptionhandling.InvalidOperationException;

public interface FuelConsumable_Interface {
    
    void refuel(double amount) throws InvalidOperationException, InvalidOperationException;
    double getFuelLevel();
    double consumeFuel(double distance) throws InsufficientFuelException;
}