Vehicle Fleet Management System

-------------------------------------
Object-Oriented Programming Features: 
-------------------------------------

1. Inheritance
- The abstract class Vehicle serves as the foundation for all vehicles.
- It defines fundamental attributes (id, model, maxSpeed, currentDistance, etc.) and common methods (move(), estimateJourneyTime()).
- Subclasses inherit from it via hierarchical inheritance:
  - LandVehicle -> Car, Truck, Bus
  - AirVehicle -> Airplane
  - WaterVehicle -> CargoShip
- This shows how common functionality resides in a parent class, while specialisations are realised in children.

2. Polymorphism
- Methods such as estimateJourneyTime() are overridden in subclasses so different types of vehicles compute journey time differently.
- Interfaces allow polymorphic usage: the application can call consumeFuel() on any object of type FuelConsumable_Interface, whether it is a Car, Bus, or Airplane.
- InsufficientFuelException and OverloadException demonstrate runtime polymorphism during different error handling situations.

3. Abstract Classes
- Vehicle is abstract and cannot be instantiated directly.
- It provides a template for all vehicles: each subclass must define fuel handling, locomotion, and maintenance rules.
- This enforces the "is-a" relationship without incomplete base objects.

4. Interfaces
- Interfaces specify common contracts that different vehicles implement in their own way:
  - FuelConsumable_Interface -> ensures vehicles deal with fuel levels
- PassengerCarrier_Interface -> ensures vehicles deal with boarding, disembarking, and tallying passengers
  - CargoCarrier_Interface -> ensures cargo vehicles deal with loading and unloading
  - Maintainable_Interface -> ensures vehicles handle tracking and maintenance
- This demonstrates multiple inheritance of type, allowing a class to inherit multiple roles.

------------------------
Compilation Instructions
------------------------

You should have Java JDK installed in order to compile and run the program.

1. Place all .java files in the same directory.
2. Open a terminal in that directory.
3. Compile all files with:
   javac vehicles\\*.java interfaces\\*.java exceptionhandling\\*.java *.java
4. Run the program with:
   java Main

---------------------
Persistence with CSV
--------------------

The system provides the ability to save and load the fleet into a CSV file.

- Save Fleet: Select the saveFleet option and this saves all vehicle information into the file fleet.csv.
- Load Fleet: Choose the loadFleet option and the fleet is loaded from the CSV.

Example CSV format:

If Car:
type,id,model,maxSpeed,mileage,wheels,fuel,currentPassengers,needsMaintenance
car,C1,Sedan,180,15000,4,40,2,false

If Truck:
type,id,model,maxSpeed,mileage,wheels,fuel,currentCargo,needsMaintenance
truck,T1,Hauler,140,80000,6,200,100,false

If Bus:
type,id,model,maxSpeed,mileage,wheels,fuel,passengerCapacity,currentPassengers,cargoCapacity,currentCargo,needsMaintenance
bus,B1,CityBus,120,60000,8,150,40,20,200,50,true

If CargoShip:
type,id,model,maxSpeed,mileage,hasSail,fuel,cargoCapacity,currentCargo,needsMaintenance
cargoship,CS1,Titanic,80,500000,true,20000,500,300,false

If Airplane:
type,id,model,maxSpeed,mileage,maxAltitude,fuel,passengerCapacity,currentPassengers,cargoCapacity,currentCargo,needsMaintenance
airplane,A1,Boeing737,900,200000,12000,10000,180,150,10000,2000,false

--------------
Using the CLI
--------------

When you run the program, you’ll see:

Welcome to Fleet Management System
1. Add Vehicle
2. Remove Vehicle
3. Start Journey
4. Refuel All
5. Refuel By ID
6. Board/Disembark Passengers
7. Load/Unload Cargo
8. Perform Maintenance
9. Generate Report
10. Save Fleet
11. Load Fleet
12. Search by Type
13. List Vehicles Needing Maintenance
14. Exit

Menu Options
------------

1. Add Vehicle
- Choose category: land, water, or air
   - Enter ID, model, max speed, current mileage
   - For land: specify Car, Truck, or Bus + number of wheels
   - For water: enter whether it has a sail (true/false)
   - For air: enter maximum altitude

2. Remove Vehicle
   - Enter vehicle ID to remove from the fleet.

3. Start Journey
   - Enter distance for all vehicles to travel.
   - Updates mileage and fuel.
   - Exceptions handled for overload or insufficient fuel.

4. Refuel All
   - Enter fuel amount to add to every fuel-using vehicle.

5. Refuel By ID
   - Enter ID and fuel amount to refuel a specific vehicle.

6. Board/Disembark Passengers
   - Pass vehicle ID, action (board or disembark), and number of passengers.
   - Raises exception if passenger capacity exceeded.

7. Load/Unload Freight
   - Pass vehicle ID, action (load or unload), and freight quantity.
   - Raises exception if freight capacity exceeded.

8. Run Maintenance
   - Resets service flags for vehicles due for maintenance.

9. Run Report
   - Displays fleet size, average efficiency, mileage, and maintenance requirements statistics.

10. Save Fleet
   - To save all vehicles to a CSV file.

11. Load Fleet
   - To reload vehicles from a CSV file.

12. Search by Type
   - Select a vehicle type (Car, Truck, Bus, CargoShip, Airplane) to filter by.

13. List Vehicles Needing Maintenance
   - Displays all vehicles flagged for maintenance.

14. Exit
   - Quits the program.

--------------------------------------------
Demo Walkthrough of Fleet Management System
--------------------------------------------

Step 1: Program Start

Welcome to Fleet Management System
1. Add Vehicle
2. Remove Vehicle
3. Start Journey
4. Refuel All
5. Refuel By ID
6. Board/Disembark Passengers
7. Load/Unload Cargo
8. Perform Maintenance
9. Generate Report
10. Save Fleet
11. Load Fleet
12. Search by Type
13. List Vehicles Needing Maintenance
14. Exit
Choose an option:

Step 2: Add a Car

Choose an option: 1
Enter type (land/water/air): land
Enter ID: C1
Enter model: Sedan
Enter max speed: 180
Enter current mileage: 200
Enter which land vehicle (Car/Bus/Truck): car
Enter number of wheels: 4
Added vehicle with ID: C1
Vehicle added successfully!

Step 3: Add a Bus

Choose an option: 1
Enter type (land/water/air): land
Enter ID: B1
Enter model: CityBus
Enter max speed: 120
Enter current mileage: 500
Enter which land vehicle (Car/Bus/Truck): bus
Enter number of wheels: 6
Added vehicle with ID: B1
Vehicle added successfully!

Step 4: Refuel by ID

Select an option: 5
Enter ID: B1
Enter amount of fuel: 100
Refueled B1 for 100.0 liters. Current fuel: 100.0

Step 5: Board Passengers into Bus

Select an option: 6
What you want to do? (Board/Disembark): board
Enter ID: B1
No of Passengers?: 30

Step 6: Start a Journey

Select an option: 3
Enter distance (in km): 50
Moved 50 km: C1.
Moved 50 km: B1.

Step 7: Generate Report

Select an option: 9

Fleet Report:
Total vehicles: 2
Car - Mileage: 250.0 km, Efficiency: 15.0 km/l
Bus - Mileage: 550.0 km, Efficiency: 8.0 km/l
Average efficiency: 11.5 km/l
Total mileage: 800.0 km
Vehicle counts by type:
  Cars: 1
  Trucks: 0
  Buses: 1
  CargoShips: 0
  Airplanes: 0
Vehicles needing maintenance: 0

Step 8: Save Fleet

Choose an option: 10
Fleet saved to fleet.csv
Fleet saved.

Step 9: Exit

Choose an option: 14
Exiting Fleet Management System. Goodbye!

------------------------
Expected Output Summary
------------------------

- Adding vehicles confirms success
- Simulated trips update fuel, distance, and time
- Exceptions are thrown when limits (fuel, capacity) are exceeded
- Saving generates a CSV file, loading restores it
- User Friendly and does all the work with ease
