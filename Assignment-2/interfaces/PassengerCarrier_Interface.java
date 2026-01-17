package interfaces;  
import exceptionhandling.*;

public interface PassengerCarrier_Interface {

    void boardPassengers(int count) throws OverloadException;
    void disembarkPassengers(int count) throws InvalidOperationException;
    int getPassengerCapacity();
    int getCurrentPassengers();
}
