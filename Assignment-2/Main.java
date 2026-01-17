import java.util.*;
import interfaces.*;
import vehicles.*;

public class Main {
    // Making the arraylist for FleetManager
    private static FleetManager manager = new FleetManager();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        // CLI Implementation with several options to choose
        while (true) {
            options();
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine().trim();

            if (choice.equals("1")) {
                addVehicle();
            } 
            else if (choice.equals("2")) {
                removeVehicle();
            } 
            else if (choice.equals("3")) {
                startJourney();
            } 
            else if (choice.equals("4")) {
                refuelAll();
            }
            else if (choice.equals("5")) {
                System.out.print("Enter ID: ");
                String id = scanner.nextLine().trim();
                System.out.print("Enter fuel amount: ");
                double num = Double.parseDouble(scanner.nextLine().trim());
                manager.refuelByID(id, num);
            } 
            else if (choice.equals("6")) {
                System.out.print("What do you want to do? (Board/Disembark): ");
                String idea = scanner.nextLine().trim().toLowerCase();
                System.out.print("Enter ID: ");
                String id = scanner.nextLine().trim();
                System.out.print("How many Passengers?: ");
                int num = Integer.parseInt(scanner.nextLine().trim());

                try {
                    if (idea.equals("board")) {
                        manager.add_Passengers(id, num);
                    } else {
                        manager.remove_Passengers(id, num);
                    }
                } catch (Exception e) {
                    System.out.println("Error: " + e.getMessage());
                }
            } 
            else if (choice.equals("7")) {
                System.out.print("What do you want to do? (Load/Unload): ");
                String idea = scanner.nextLine().trim().toLowerCase();
                System.out.print("Enter ID: ");
                String id = scanner.nextLine().trim();
                System.out.print("Enter weight: ");
                double num = Double.parseDouble(scanner.nextLine().trim());

                try {
                    if (idea.equals("load")) {
                        manager.add_Cargo(id, num);
                    } else {
                        manager.remove_Cargo(id, num);
                    }
                } catch (Exception e) {
                    System.out.println("Error: " + e.getMessage());
                }
            } 
            else if (choice.equals("8")) {
                manager.maintainAll();
            } 
            else if (choice.equals("9")) {
                System.out.println(manager.generateReport());
                showUniqueModels();
                System.out.println(("\n"));
                manager.showFastestVehicle();
                System.out.println(("\n"));
                manager.showSlowestVehicle();
            } 
            else if (choice.equals("10")) {
                saveFleet();
            } 
            else if (choice.equals("11")) {
                loadFleet();
            } 
            else if (choice.equals("12")) {
                searchByType();
            } 
            else if (choice.equals("13")) {
                listMaintenanceNeeds();
            } 
            else if (choice.equals("14")) { 
                System.out.print("Sort by which paramter? (MaxSpeed/Model/Efficiency): ");
                String param = scanner.nextLine().trim().toLowerCase();

                if(param.equals("maxspeed")) {
                    manager.showFleetSortedByMaxSpeed();
                }
                else if(param.equals("model")) {
                    manager.showFleetSortedByModel();
                }
                else if(param.equals("efficiency")) {
                    manager.showFleetSortedByEfficiency();
                }
                else {
                    System.out.print("Please type a valid paramter");
                }
            }
            else if (choice.equals("15")) { 
                break;
            } 
            else {
                System.out.println("Invalid option. Please try again.");
            }
        }

        System.out.println("Exiting Fleet Management System. Goodbye!");
    }

    // Features of the FleetManager System
    private static void options() {
        System.out.println("\nWelcome to Fleet Management System");
        System.out.println("1. Add Vehicle");
        System.out.println("2. Remove Vehicle");
        System.out.println("3. Start Journey");
        System.out.println("4. Refuel All");
        System.out.println("5. Refuel By ID");
        System.out.println("6. Board/Disembark Passengers");
        System.out.println("7. Load/Unload Cargo");
        System.out.println("8. Perform Maintenance");
        System.out.println("9. Generate Report");
        System.out.println("10. Save Fleet");
        System.out.println("11. Load Fleet");
        System.out.println("12. Search by Type");
        System.out.println("13. List Vehicles Needing Maintenance");
        System.out.println("14. Sort by Parameter");
        System.out.println("15. Exit"); 
    }

    // Getting the Basic Details Input
    private static Object[] getBasicVehicleInfo() {
        System.out.print("Enter ID: ");
        String id = scanner.nextLine().trim();
    
        System.out.print("Enter model: ");
        String model = scanner.nextLine().trim();
    
        double maxSpeed;
        while (true) {
            System.out.print("Enter Maxspeed: ");
            maxSpeed = Double.parseDouble(scanner.nextLine().trim());
            if (maxSpeed > 0) break;
            System.out.println("Speed cannot be non-positive. Please enter a valid value.");
        }
    
        double mileage;
        while (true) {
            System.out.print("Enter current mileage: ");
            mileage = Double.parseDouble(scanner.nextLine().trim());
            if (mileage >= 0) break;
            System.out.println("Mileage cannot be negative. Please enter a valid value.");
        }
    
        return new Object[]{id, model, maxSpeed, mileage};
    }

    // Addition of the Vehicle to the management system
    private static void addVehicle() {
        try {
            System.out.print("Enter type (land/water/air): ");
            String type = scanner.nextLine().trim().toLowerCase();

            Object[] baseInfo = getBasicVehicleInfo();
            String id = (String) baseInfo[0];
            String model = (String) baseInfo[1];
            double maxSpeed = (double) baseInfo[2];
            double mileage = (double) baseInfo[3];

            Vehicle v = null;

            switch (type) {
                case "land":
                    System.out.print("Enter which land vehicle (Car/Bus/Truck): ");
                    String vtype = scanner.nextLine().trim().toLowerCase();
                    System.out.print("Enter number of wheels: ");
                    int wheels = Integer.parseInt(scanner.nextLine().trim());

                    if (vtype.equals("car")) {
                        v = new Car(id, model, maxSpeed, mileage, wheels);
                    } else if (vtype.equals("truck")) {
                        v = new Truck(id, model, maxSpeed, mileage, wheels);
                    } else if (vtype.equals("bus")) {
                        v = new Bus(id, model, maxSpeed, mileage, wheels);
                    }
                    break;

                case "water":
                    System.out.print("Does it have sail? (true/false): ");
                    boolean hasSail = Boolean.parseBoolean(scanner.nextLine().trim());
                    v = new CargoShip(id, model, maxSpeed, mileage, hasSail);
                    break;

                case "air":
                    System.out.print("What is the maximum altitude: ");
                    double maxAltitude = Double.parseDouble(scanner.nextLine().trim());
                    v = new Airplane(id, model, maxSpeed, mileage, maxAltitude);
                    break;
            }

            if (v != null) {
                manager.addVehicle(v);
                System.out.println("Vehicle added successfully!");
            } else {
                System.out.println("Invalid vehicle type.");
            }

        } catch (Exception e) {
            System.out.println("Could not add the vehicle due to: " + e.getMessage());
            scanner.nextLine();
        }
    }

    // Removal of the Vehicle to the management system
    private static void removeVehicle() {
        try {
            System.out.print("Enter vehicle ID to remove: ");
            String id = scanner.nextLine().trim();
            manager.removeVehicle(id);
        } catch (Exception e) {
            System.out.println("Error removing vehicle: " + e.getMessage());
        }
    }

    // Method to call startAllJourneys function, to move all the vehicles
    private static void startJourney() {
        System.out.print("Enter distance (in km): ");
        double distance = Double.parseDouble(scanner.nextLine().trim());
        manager.startAllJourneys(distance);
    }

    // When called, Refuels all the vehicle present in the system
    private static void refuelAll() {
        System.out.print("Enter fuel amount: ");
        double amt = Double.parseDouble(scanner.nextLine().trim());

        for (Vehicle v : manager.getFleet()) {
            if (v instanceof FuelConsumable_Interface fc) {
                try {
                    fc.refuel(amt);
                } catch (Exception ex) {
                    System.out.println("Refuel error for " + v.getId() + ": " + ex.getMessage());
                }
            }
        }
    }

    // Saves all the necessary data to a CSV file
    private static void saveFleet() {
        manager.saveToFile("fleet.csv");
    }

    // Loads all the details of the vehicles from CSV file and Adds them to the system
    private static void loadFleet() {
        manager.loadFromFile("fleet.csv");
    }

    // Gives all the vehicle details of a certain type
    private static void searchByType() {
        System.out.print("Enter type to search (Car/Truck/Bus/CargoShip/Airplane): ");
        String type = scanner.nextLine().trim().toLowerCase();

        Class<?> class_name = null;
        if (type.equals("car")) class_name = Car.class;
        else if (type.equals("truck")) class_name = Truck.class;
        else if (type.equals("bus")) class_name = Bus.class;
        else if (type.equals("cargoship")) class_name = CargoShip.class;
        else if (type.equals("airplane")) class_name = Airplane.class;

        if (class_name != null) {
            List<Vehicle> results = manager.searchByType(class_name);
            if (results.isEmpty()) {
                System.out.println("No vehicles of type " + type + " found.");
            } else {
                System.out.println("Found " + results.size() + " " + type + "(s):");
                for (Vehicle v : results) {
                    v.displayInfo();
                }
            }
        } else {
            System.out.println("Invalid type.");
        }
    }

    // Gives the vehicle which needs Maintenance
    private static void listMaintenanceNeeds() {
        List<Vehicle> needing = manager.getVehiclesNeedingMaintenance();
        if (needing.isEmpty()) {
            System.out.println("No vehicles need maintenance.");
        } else {
            System.out.println("Vehicles needing maintenance:");
            for (Vehicle v : needing) {
                v.displayInfo();
            }
        }
    }

    // Shows All the unique models present in the system
    private static void showUniqueModels() {
        Set<String> models = manager.getAllModelsSorted(); 
        if (models == null || models.isEmpty()) {
            System.out.println("No models available.");
            return;
        }

        System.out.println("Unique Models:");
        for (String m : models) {
            System.out.println("- " + m);
        }
    }
}
