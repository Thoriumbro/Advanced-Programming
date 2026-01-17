import vehicles.Vehicle;
import java.util.ArrayList;
import java.util.List;

public class FleetManager {

    private final List<Vehicle> vehicles = new ArrayList<>();

    public void addVehicle(Vehicle v) {
        vehicles.add(v);
    }

    public List<Vehicle> getVehicles() {
        return vehicles;
    }
}
