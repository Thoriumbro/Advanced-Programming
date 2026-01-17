import java.io.*;
import java.util.*;
import interfaces.*;
import exceptionhandling.*;
import vehicles.*;

public class FleetManager {
    // Making a list and set to keep track of fleet and model names
    private List<Vehicle> fleet;
    private Set<String> modelNames; 

    // Constructor initialises the array list and tree set
    public FleetManager() {
        fleet = new ArrayList<>();
        modelNames = new TreeSet<>();
    }

    // To add a vehicle to our system
    public void addVehicle(Vehicle v) throws InvalidOperationException {
        for (int i = 0; i < fleet.size(); i++) {
            Vehicle your_vehicle = fleet.get(i);
            if (your_vehicle.getId().equals(v.getId())) {
                throw new InvalidOperationException("There is a duplicate vehicle with ID: " + v.getId());
            }
        }

        fleet.add(v);
        modelNames.add(v.getModel());

        System.out.println("Added vehicle with ID: " + v.getId());
    }

    // To remove a vehicle from the system if it exists
    public void removeVehicle(String id) throws InvalidOperationException {
        Vehicle removedVehicle = null;

        for (int i = 0; i < fleet.size(); i++) {
            Vehicle v = fleet.get(i);
            if (v.getId().equals(id)) {
                removedVehicle = v;
                fleet.remove(i);
                break;
            }
        }

        if (removedVehicle == null) {
            throw new InvalidOperationException("Vehicle ID not found: " + id);
        }

        boolean stillExists = false;
        for (Vehicle x : fleet) {
            if (x.getModel().equals(removedVehicle.getModel())) {
                stillExists = true;
                break;
            }
        }
        if (!stillExists) {
            modelNames.remove(removedVehicle.getModel());
        }

        System.out.println("Removed vehicle with ID: " + id);
    }

    // To refuel the vehicle using its Id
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

    // Used to add passengers to the vehicle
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

    // Used to remove passengers from the vehicle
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

    // Used to add cargo to the vehicle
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

    // Used to remove cargo from the vehicle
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

    // Makes all the vehicle present in the system move by a certain distance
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

    // To get the total fuel consumed by the vehicle after it moved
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

    // To Maintain the vehicles if needed
    public void maintainAll() {
        for (int i = 0; i < fleet.size(); i++) {
            Maintainable_Interface m = (Maintainable_Interface) fleet.get(i);
            if (m.needsMaintenance()) {
                m.performMaintenance();
            }
        }
    }

    // Search a type of a vehicle
    public List<Vehicle> searchByType(Class<?> type) {
        List<Vehicle> results = new ArrayList<>();
        for (Vehicle v : fleet) {
            if (type.isInstance(v)) {
                results.add(v);
            }
        }
        return results;
    }
    
    // Generating a basic report of the system
    public String generateReport() {
        String report = "";
        report += "\nFleet Report: \n\n";
        report += "Total Vehicles: " + fleet.size() + "\n\n";

        double totalEfficiency = 0;
        double totalMileage = 0;

        int carCount = 0, truckCount = 0, busCount = 0, cargoShipCount = 0, airplaneCount = 0;

        if (fleet.isEmpty()) {
            report += "No vehicles in the fleet.\n";
        } else {
            report += "Vehicle Details:\n";
            report += "-----------------\n";

            for (Vehicle v : fleet) {
                report += String.format("%-12s | Mileage: %-8.2f km | Efficiency: %.2f km/l\n",
                        v.getClass().getSimpleName(),
                        v.getCurrentMileage(),
                        v.calculateFuelEfficiency());

                totalEfficiency += v.calculateFuelEfficiency();
                totalMileage += v.getCurrentMileage();

                if (v instanceof Car) carCount++;
                else if (v instanceof Truck) truckCount++;
                else if (v instanceof Bus) busCount++;
                else if (v instanceof CargoShip) cargoShipCount++;
                else if (v instanceof Airplane) airplaneCount++;
            }
        }

        double avgEfficiency = fleet.isEmpty() ? 0 : totalEfficiency / fleet.size();

        report += "\nSummary:\n";
        report += "---------------------------------------------\n";
        report += String.format("Average Efficiency: %.2f km/l\n", avgEfficiency);
        report += String.format("Total Mileage: %.2f km\n\n", totalMileage);

        report += "Vehicle Count by Type:\n";
        report += "---------------------------------------------\n";
        report += "  Cars:        " + carCount + "\n";
        report += "  Trucks:      " + truckCount + "\n";
        report += "  Buses:       " + busCount + "\n";
        report += "  Cargo Ships: " + cargoShipCount + "\n";
        report += "  Airplanes:   " + airplaneCount + "\n\n";

        List<Vehicle> needing = getVehiclesNeedingMaintenance();
        report += "Vehicles Needing Maintenance: " + needing.size() + "\n";
        report += "\n";

        return report;
    }

    // Gives the vehicles which needs maintainance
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

    // Saves the details of the vehicles present in the system to CSV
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

    // Loads the details of the vehicles present in the CSV to system
    public void loadFromFile(String filename) {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                Vehicle v = createVehicleFromCSV(parts);
                if (v != null) {
                    fleet.add(v);
                    modelNames.add(v.getModel()); 
                }
            }
            System.out.println("Fleet loaded from " + filename);
        } catch (Exception e) {
            System.out.println("Error loading fleet: " + e.getMessage());
        }
    }

    // Used to initialise the vehicle which are when loaded from the CSV
    private Vehicle createVehicleFromCSV(String[] parts) throws InvalidOperationException {
        String type = parts[0].trim().toLowerCase();
        String id = parts[1].trim();
        String model = parts[2].trim();
        double maxSpeed;
        try {
            maxSpeed = Double.parseDouble(parts[3].trim());
            if (maxSpeed <= 0) return null;  
        } catch (NumberFormatException e) {
            return null;                     
        }

        double mileage;
        try {
            mileage = Double.parseDouble(parts[4].trim());
            if (mileage < 0) return null;    
        } catch (NumberFormatException e) {
            return null;                      
        }

        try {
            switch (type) {
                case "car": {
                    int wheels = Integer.parseInt(parts[5]);
                    double fuel = Double.parseDouble(parts[6]);
                    int currentPassengers = Integer.parseInt(parts[8]);
                    boolean needsMaint = Boolean.parseBoolean(parts[9]);

                    Car c = new Car(id, model, maxSpeed, mileage, wheels);
                    if (fuel > 0) {
                        c.refuel(fuel);
                    }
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
                    if (fuel > 0) {
                        t.refuel(fuel);
                    }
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
                    if (fuel > 0) {
                        b.refuel(fuel);
                    }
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
                    if (fuel > 0) {
                        cs.refuel(fuel);
                    }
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
                    if (fuel > 0) {
                        a.refuel(fuel);
                    }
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

    // Return sorted unique models
    public Set<String> getAllModelsSorted() {
        return modelNames;
    }

    // Shows the Vehicle sorted by their max speed
    public void showFleetSortedByMaxSpeed() {
        List<Vehicle> sorted = new ArrayList<>(fleet);
        sorted.sort(Comparator.comparingDouble(Vehicle::getMaxSpeed).reversed());

        System.out.println("\nSorted by Max Speed (Fastest to Slowest):");
        int num = 1;
        for (Vehicle v : sorted) {
            System.out.println(num++ + ". " + v.getClass().getSimpleName() + " " + v.getId() + " - " + v.getMaxSpeed() + " km/h");
        }

        System.out.println("\n--- Details ---");
        for (Vehicle v : sorted) {
            v.displayInfo();
        }
    }

    // Shows the Vehicle sorted by their model name
    public void showFleetSortedByModel() {
        List<Vehicle> sorted = new ArrayList<>(fleet);
        sorted.sort(Comparator.comparing(Vehicle::getModel));

        System.out.println("\nSorted by Model Name: ");
        int num = 1;
        for (Vehicle v : sorted) {
            System.out.println(num++ + ". " + v.getModel() + " (" + v.getId() + ")");
        }

        System.out.println("\n--- Details ---");
        for (Vehicle v : sorted) {
            v.displayInfo();
        }
    }

    // Sorting the efficiency using the collections method
    public void showFleetSortedByEfficiency() {
        List<Vehicle> sorted = new ArrayList<>(fleet);
        sorted.sort(Comparator.comparingDouble(Vehicle::calculateFuelEfficiency).reversed());

        System.out.println("\nSorted by Fuel Efficiency (Best to Worst):");
        int rank = 1;
        for (Vehicle v : sorted) {
            System.out.println(rank++ + ". " + v.getClass().getSimpleName() + " " + v.getId() + " - " + v.calculateFuelEfficiency() + " km/l");
        }

        System.out.println("\n--- Details ---");
        for (Vehicle v : sorted) {
            v.displayInfo();
        }
    }

    // Adds unique model to the set
    public Set<String> getUniqueModels() {
        return modelNames;
    }

    // Gives the Vehicle with max speed
    public void showFastestVehicle() {
        if (fleet.isEmpty()) {
            System.out.println("No fastest vehicle. Fleet is empty.");
            return;
        }

        Vehicle v = Collections.max(fleet, Comparator.comparingDouble(Vehicle::getMaxSpeed));
        System.out.println("Fastest Vehicle:");
        v.displayInfo();
    }

    // Gives the Vehicle with lowest max speed
    public void showSlowestVehicle() {
        if (fleet.isEmpty()) {
            System.out.println("No slowest vehicle. Fleet is empty.");
            return;
        }

        Vehicle v = Collections.min(fleet, Comparator.comparingDouble(Vehicle::getMaxSpeed));
        System.out.println("Slowest Vehicle:");
        v.displayInfo();
    }

    // for utility
    public List<Vehicle> getFleet() {
        return fleet;
    }
}
