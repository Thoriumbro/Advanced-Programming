import java.io.*;
import java.util.*;
import interfaces.*;                 
import exceptionhandling.*;
import vehicles.*;

public class FleetManager {
    private List<Vehicle> fleet;

    public FleetManager() {
        fleet = new ArrayList<>();
    }

    public void addVehicle(Vehicle v) throws InvalidOperationException {

        for (int i = 0; i < fleet.size(); i++) {
            Vehicle your_vehicle = fleet.get(i);
            if (your_vehicle.getId().equals(v.getId())) {
                throw new InvalidOperationException("There is a duplicate vehicle with ID: " + v.getId());
            }
        }

        fleet.add(v);
        System.out.println("Added vehicle with ID: " + v.getId());
    }

    public void removeVehicle(String id) throws InvalidOperationException {
        boolean removed = false;

        for (int i = 0; i < fleet.size(); i++) {
            Vehicle v = fleet.get(i);
            if (v.getId().equals(id)) {
                fleet.remove(i);  
                removed = true;
                break;             
            }
        }

        if (!removed) {
            throw new InvalidOperationException("Vehicle ID not found: " + id);
        }
        System.out.println("Removed vehicle with ID: " + id);
    }

    public void refuelByID(String id, double amount) {
        for (Vehicle v : fleet) {
            if (v.getId().equals(id)) {
                if (v instanceof FuelConsumable_Interface fc) {
                    try {
                        fc.refuel(amount);
                        System.out.println("Refueled " + v.getId() + " by " + amount + " liters. Current fuel: " + fc.getFuelLevel());
                    } catch (Exception e) {
                        System.out.println("Error refueling vehicle " + id + ": " + e.getMessage());
                    }
                } else {
                    System.out.println("Vehicle " + id + " does not use fuel.");
                }
                return;
            }
        }
        System.out.println("Vehicle with ID " + id + " not found in fleet.");
    }

    public void add_Passengers(String id, int count) throws InvalidOperationException, OverloadException {
        for (Vehicle v : fleet) {
            if (v.getId().equals(id)) {
                if (v instanceof PassengerCarrier_Interface) {
                    ((PassengerCarrier_Interface) v).boardPassengers(count);
                } else {
                    throw new InvalidOperationException("Vehicle " + id + " cannot carry passengers.");
                }
                return; 
            }
        }
        throw new InvalidOperationException("Vehicle with ID " + id + " not found in fleet.");
    }

    public void remove_Passengers(String id, int count) throws InvalidOperationException {
        for (Vehicle v : fleet) {
            if (v.getId().equals(id)) {
                if (v instanceof PassengerCarrier_Interface) {
                    ((PassengerCarrier_Interface) v).disembarkPassengers(count);
                } else {
                    throw new InvalidOperationException("Vehicle " + id + " cannot carry passengers.");
                }
                return; 
            }
        }
        throw new InvalidOperationException("Vehicle with ID " + id + " not found in fleet.");
    }

    public void add_Cargo(String id, double amount) throws InvalidOperationException, OverloadException {
        for (Vehicle v : fleet) {
            if (v.getId().equals(id)) {
                if (v instanceof CargoCarrier_Interface) {
                    ((CargoCarrier_Interface) v).loadCargo(amount);
                } else {
                    throw new InvalidOperationException("Vehicle " + id + " cannot carry cargo.");
                }
                return; 
            }
        }
        throw new InvalidOperationException("Vehicle with ID " + id + " not found in fleet.");
    }

    public void remove_Cargo(String id, double amount) throws InvalidOperationException {
        for (Vehicle v : fleet) {
            if (v.getId().equals(id)) {
                if (v instanceof CargoCarrier_Interface) {
                    ((CargoCarrier_Interface) v).unloadCargo(amount); 
                } else {
                    throw new InvalidOperationException("Vehicle " + id + " cannot carry cargo.");
                }
                return; 
            }
        }
        throw new InvalidOperationException("Vehicle with ID " + id + " not found in fleet.");
    }

    public void startAllJourneys(double distance) {

        for (int i = 0; i < fleet.size(); i++) {
            Vehicle v = fleet.get(i);
            try {
                v.move(distance);
            } catch (Exception e) {
                System.out.println("Journey failed for " + v.getId() + ": " + e.getMessage());
            }
        }
    }

    public double getTotalFuelConsumption(double distance) {
        double total = 0;

        for (int i = 0; i < fleet.size(); i++) {

            if (fleet.get(i) instanceof FuelConsumable_Interface) {
                FuelConsumable_Interface fuelCI = (FuelConsumable_Interface) fleet.get(i);
                try {
                    total += fuelCI.consumeFuel(distance);
                } catch (Exception e) {
                    Vehicle v = (Vehicle) fuelCI;
                    System.out.println("Fuel error for " + v.getId() + ": " + e.getMessage());
                }
            }
        }
        return total;
    }

    public void maintainAll() {
        for (int i = 0; i < fleet.size(); i++) {
            Maintainable_Interface m = (Maintainable_Interface) fleet.get(i);
            if (m.needsMaintenance()) {
                m.performMaintenance();
            }
        }
    }

    public List<Vehicle> searchByType(Class<?> type) {
        List<Vehicle> results = new ArrayList<>();
        for (Vehicle v : fleet) {
            if (type.isInstance(v)) {
                results.add(v);
            }
        }
        return results;
    }

    public void sortFleetByEfficiency() {
        Collections.sort(fleet); 
    }

    public String generateReport() {
        String report = "Fleet Report:\n";
        report += "Total vehicles: " + fleet.size() + "\n";

        double totalEfficiency = 0;
        double totalMileage = 0;

        int carCount = 0, truckCount = 0, busCount = 0, cargoShipCount = 0, airplaneCount = 0;

        for (Vehicle v : fleet) {
            report += v.getClass().getSimpleName() + " - Mileage: " + v.getCurrentMileage() + " km, Efficiency: " + v.calculateFuelEfficiency() + " km/l\n";

            totalEfficiency += v.calculateFuelEfficiency();
            totalMileage += v.getCurrentMileage();

            if (v instanceof Car) carCount++;
            else if (v instanceof Truck) truckCount++;
            else if (v instanceof Bus) busCount++;
            else if (v instanceof CargoShip) cargoShipCount++;
            else if (v instanceof Airplane) airplaneCount++;
        }

        double avgEfficiency;
        if (fleet.isEmpty()) {
            avgEfficiency = 0;
        } else {
            avgEfficiency = totalEfficiency / fleet.size();
        }

        report += "Average efficiency: " + avgEfficiency + " km/l\n";
        report += "Total mileage: " + totalMileage + " km\n";
        report += "Vehicle counts by type:\n";
        report += "  Cars: " + carCount + "\n";
        report += "  Trucks: " + truckCount + "\n";
        report += "  Buses: " + busCount + "\n";
        report += "  CargoShips: " + cargoShipCount + "\n";
        report += "  Airplanes: " + airplaneCount + "\n";

        List<Vehicle> needing = getVehiclesNeedingMaintenance();
        report += "Vehicles needing maintenance: " + needing.size() + "\n";

        return report;
    }


    public List<Vehicle> getVehiclesNeedingMaintenance() {
    List<Vehicle> needing = new ArrayList<Vehicle>();

    for (int i = 0; i < fleet.size(); i++) {
        Vehicle v = fleet.get(i);

        if (v instanceof Maintainable_Interface) {
            Maintainable_Interface m = (Maintainable_Interface) v;
            if (m.needsMaintenance()) {
                needing.add(v);
            }
        }
    }

    return needing;
    }

    public void saveToFile(String filename) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(filename))) {
            for (Vehicle v : fleet) {
                if (v instanceof Car) {
                    Car c = (Car) v;
                    pw.println("Car," + c.getId() + "," + c.getModel() + "," + c.getMaxSpeed() + "," + c.getCurrentMileage() + "," + c.getWheels() + "," + c.getfuelLevel() + "," + c.getPassengerCapacity() + "," + c.getCurrentPassengers() + "," + c.needsMaintenance());
                } 
                else if (v instanceof Truck) {
                    Truck t = (Truck) v;
                    pw.println("Truck," + t.getId() + "," + t.getModel() + "," + t.getMaxSpeed() + "," + t.getCurrentMileage() + "," + t.getWheels() + "," + t.getfuelLevel() + "," + t.getCargoCapacity() + "," + t.getCurrentCargo() +  "," + t.needsMaintenance());
                } 
                else if (v instanceof Bus) {
                    Bus b = (Bus) v;
                    pw.println("Bus," + b.getId() + "," + b.getModel() + "," + b.getMaxSpeed() + "," + b.getCurrentMileage() + "," + b.getWheels() + "," + b.getfuelLevel() + "," + b.getPassengerCapacity() + "," + b.getCurrentPassengers() + "," + b.getCargoCapacity() + "," + b.getCurrentCargo() + "," + b.needsMaintenance());
                } 
                else if (v instanceof CargoShip) {
                    CargoShip cs = (CargoShip) v;
                    pw.println("CargoShip," + cs.getId() + "," + cs.getModel() + "," + cs.getMaxSpeed() + "," + cs.getCurrentMileage() + "," + cs.gethasSail() + "," + cs.getfuelLevel() + "," + cs.getCargoCapacity() + "," + cs.getCurrentCargo() + "," + cs.needsMaintenance());
                } 
                else if (v instanceof Airplane) {
                    Airplane a = (Airplane) v;
                    pw.println("Airplane," + a.getId() + "," + a.getModel() + "," + a.getMaxSpeed() + "," + a.getCurrentMileage() + "," + a.getMaxAltitude() + "," + a.getfuelLevel() + "," + a.getPassengerCapacity() + "," + a.getCurrentPassengers() + "," + a.getCargoCapacity() + "," + a.getCurrentCargo() + "," + a.needsMaintenance());
                }
            }
            System.out.println("Fleet saved to " + filename);
        } catch (IOException e) {
            System.out.println("Error saving fleet: " + e.getMessage());
        }
    }

    public void loadFromFile(String filename) {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                Vehicle v = createVehicleFromCSV(parts);
                if (v != null) {
                    fleet.add(v);
                }
            }
            System.out.println("Fleet loaded from " + filename);
        } catch (Exception e) { 
            System.out.println("Error loading fleet: " + e.getMessage());
        }
    }

    private Vehicle createVehicleFromCSV(String[] parts) throws InvalidOperationException {
        String type = parts[0].toLowerCase();
        String id = parts[1];
        String model = parts[2];
        double maxSpeed = Double.parseDouble(parts[3]);
        double mileage = Double.parseDouble(parts[4]);

        try {
            switch (type) {
                case "car": {
                    int wheels = Integer.parseInt(parts[5]);
                    double fuel = Double.parseDouble(parts[6]);
                    int currentPassengers = Integer.parseInt(parts[8]);
                    boolean needsMaint = Boolean.parseBoolean(parts[9]);

                    Car c = new Car(id, model, maxSpeed, mileage, wheels);
                    c.refuel(fuel);
                    try {
                        c.boardPassengers(currentPassengers);
                    } catch (OverloadException e) {
                        System.out.println("Passenger overload for car " + id + ": " + e.getMessage());
                    }
                    c.setNeedsMaintenance(needsMaint);
                    return c;
                }

                case "truck": {
                    int wheels = Integer.parseInt(parts[5]);
                    double fuel = Double.parseDouble(parts[6]);
                    double currentCargo = Double.parseDouble(parts[8]);
                    boolean needsMaint = Boolean.parseBoolean(parts[9]);

                    Truck t = new Truck(id, model, maxSpeed, mileage, wheels);
                    t.refuel(fuel);
                    try {
                        t.loadCargo(currentCargo);
                    } catch (OverloadException e) {
                        System.out.println("Cargo overload for truck " + id + ": " + e.getMessage());
                    }
                    t.setNeedsMaintenance(needsMaint);
                    return t;
                }

                case "bus": {
                    int wheels = Integer.parseInt(parts[5]);
                    double fuel = Double.parseDouble(parts[6]);
                    int currentPassengers = Integer.parseInt(parts[8]);
                    double currentCargo = Double.parseDouble(parts[10]);
                    boolean needsMaint = Boolean.parseBoolean(parts[11]);

                    Bus b = new Bus(id, model, maxSpeed, mileage, wheels);
                    b.refuel(fuel);
                    try {
                        b.boardPassengers(currentPassengers);
                    } catch (OverloadException e) {
                        System.out.println("Passenger overload for bus " + id + ": " + e.getMessage());
                    }
                    try {
                        b.loadCargo(currentCargo);
                    } catch (OverloadException e) {
                        System.out.println("Cargo overload for bus " + id + ": " + e.getMessage());
                    }
                    b.setNeedsMaintenance(needsMaint);
                    return b;
                }

                case "cargoship": {
                    boolean hasSail = Boolean.parseBoolean(parts[5]);
                    double fuel = Double.parseDouble(parts[6]);
                    double currentCargo = Double.parseDouble(parts[8]);
                    boolean needsMaint = Boolean.parseBoolean(parts[9]);

                    CargoShip cs = new CargoShip(id, model, maxSpeed, mileage, hasSail);
                    cs.refuel(fuel);
                    try {
                        cs.loadCargo(currentCargo);
                    } catch (OverloadException e) {
                        System.out.println("Cargo overload for cargo ship " + id + ": " + e.getMessage());
                    }
                    cs.setNeedsMaintenance(needsMaint);
                    return cs;
                }

                case "airplane": {
                    double maxAltitude = Double.parseDouble(parts[5]);
                    double fuel = Double.parseDouble(parts[6]);
                    int currentPassengers = Integer.parseInt(parts[8]);
                    double currentCargo = Double.parseDouble(parts[10]);
                    boolean needsMaint = Boolean.parseBoolean(parts[11]);

                    Airplane a = new Airplane(id, model, maxSpeed, mileage, maxAltitude);
                    a.refuel(fuel);
                    try {
                        a.boardPassengers(currentPassengers);
                    } catch (OverloadException e) {
                        System.out.println("Passenger overload for airplane " + id + ": " + e.getMessage());
                    }
                    try {
                        a.loadCargo(currentCargo);
                    } catch (OverloadException e) {
                        System.out.println("Cargo overload for airplane " + id + ": " + e.getMessage());
                    }
                    a.setNeedsMaintenance(needsMaint);
                    return a;
                }

                default:
                    System.out.println("Unknown vehicle type: " + type);
                    return null;
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format in CSV for vehicle ID " + id + ": " + e.getMessage());
            return null;
        }
    }

    public List<Vehicle> getFleet() {
        return fleet;
    }
}
