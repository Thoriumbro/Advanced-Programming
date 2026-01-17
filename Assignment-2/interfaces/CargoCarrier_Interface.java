package interfaces;  
import exceptionhandling.*; 

public interface CargoCarrier_Interface {
    
    void loadCargo(double weight) throws OverloadException;
    void unloadCargo(double weight) throws InvalidOperationException;
    double getCargoCapacity();
    double getCurrentCargo();
}
