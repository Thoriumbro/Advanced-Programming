Vehicle Fleet Management System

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

------------------------------------
Use of Collections and Justification
------------------------------------

The system uses many collections features present in java like the system uses Collections.sort to sort the fleet based on different parameters and Collections.min and Collections.max to find the slowest and fastest vehicles.
Other than that the main Collections data structures used in the system are:

1. List<Vehicle> fleet
Choice: ArrayList
Reason: The fleet needs to store vehicles in the order they are added. An ArrayList provides fast access by index, simple iteration, and flexible growth as vehicles are added or removed. It works well for operations like looping, sorting, and searching by ID.

How it's used:
- Stores every Vehicle in the system
- Supports adding, removing, sorting, and filtering vehicles
- Iterated often for operations such as refueling, maintenance, and generating reports

2. Set<String> modelNames
Choice: TreeSet
Reason: The system needs to maintain unique model names, sorted automatically. A TreeSet offers no duplicates and maintains elements in ascending sorted order. This makes it easy to retrieve all distinct vehicle models neatly sorted for display or reporting.

How it's used:
- Stores model names of vehicles currently in the fleet
- Updated whenever a vehicle is added or removed
- Helps show unique models using getAllModelsSorted() or getUniqueModels()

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

-----------------------
File I/O Implementation
-----------------------

The class supports saving and loading the fleet to and from a CSV file.

1. Saving to File (CSV)
Method: saveToFile(String filename)

Approach: Uses FileWriter wrapped with PrintWriter
Why:
PrintWriter makes it easy to write formatted text using println().

How it works:
- Iterates through each vehicle in the fleet
- Checks the actual type of vehicle using instanceof
- Writes a CSV line with all required details of that vehicle type
- Saves key state values like current fuel, passengers, cargo, mileage and maintenance status so that data can be restored later

This allows the fleet to be saved in a readable format while preserving state.

2. Loading from File (CSV)
Method: loadFromFile(String filename)

Approach: Uses BufferedReader to read the file line by line
Why:
BufferedReader is efficient for reading text files.

How it works:
- Reads one line at a time, splits it using comma (,)
- Sends the values to createVehicleFromCSV() to build the Vehicle object
- Adds the created Vehicle to the ArrayList
- Updates the TreeSet with its model name

This loads the fleet back into the system with the same state it had when saved.

3. Vehicle Reconstruction
Method: createVehicleFromCSV(String[] parts)

- Converts the CSV row back into its specific Vehicle object
- Validates speed, mileage, and other number-based data
- Restores passengers, cargo, and fuel levels
- Restores maintenance state
- Catches and handles invalid or overloaded values, preventing system crashes

This ensures that the system stays stable even if the CSV file has incorrect or corrupted data.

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
14. Sort by Parameter
15. Exit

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

14. Sort by Parameter
   - Displays all vehicles sorted according to the parameter (maxspeed/model/efficiency)

14. Exit
   - Quits the program.

--------------------------------------------
Demo Walkthrough of Fleet Management System
--------------------------------------------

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
14. Sort by Parameter
15. Exit
Choose an option: 1

Enter type (land/water/air): land
Enter ID: C01
Enter model: Swift
Enter Maxspeed: 160
Enter current mileage: 1200
Enter which land vehicle (Car/Bus/Truck): car
Enter number of wheels: 4
Vehicle added successfully!

--------------------------------------------------------------------

Choose an option: 1

Enter type (land/water/air): land
Enter ID: B01
Enter model: Volvo
Enter Maxspeed: 110
Enter current mileage: 8000
Enter which land vehicle (Car/Bus/Truck): bus
Enter number of wheels: 6
Vehicle added successfully!

--------------------------------------------------------------------

Choose an option: 1

Enter type (land/water/air): air
Enter ID: A01
Enter model: Boeing737
Enter Maxspeed: 900
Enter current mileage: 150000
What is the maximum altitude: 12000
Vehicle added successfully!

--------------------------------------------------------------------

Choose an option: 9
Fleet Report(Not all features mentioned) :
ID: C01 | Model: Swift | MaxSpeed: 160 | Mileage: 1200
ID: B01 | Model: Volvo | MaxSpeed: 110 | Mileage: 8000
ID: A01 | Model: Boeing737 | MaxSpeed: 900 | Mileage: 150000

Unique Models:
- Boeing737
- Swift
- Volvo

Fastest Vehicle:
Boeing737 with MaxSpeed 900 km/h

Slowest Vehicle:
Volvo with MaxSpeed 110 km/h

--------------------------------------------------------------------

Choose an option: 3
Enter distance (in km): 200
All vehicles attempt to start journey of 200 km.
Swift driving...
Volvo driving...
Boeing737 flying...

--------------------------------------------------------------------

Choose an option: 6
What do you want to do? (Board/Disembark): board
Enter ID: B01
How many Passengers?: 20
20 passengers boarded on Volvo

--------------------------------------------------------------------

Choose an option: 7
What do you want to do? (Load/Unload): load
Enter ID: A01
Enter weight: 5000
5000 kg cargo loaded onto Boeing737

--------------------------------------------------------------------

Choose an option: 8
Maintenance performed on all vehicles.

--------------------------------------------------------------------

Choose an option: 10
Saving fleet to CSV...
Fleet saved successfully to fleet.csv

--------------------------------------------------------------------

Choose an option: 11
Loading fleet from file...
Fleet loaded successfully from fleet.csv

--------------------------------------------------------------------

Choose an option: 12
Enter type to search (Car/Truck/Bus/CargoShip/Airplane): bus
Found 1 bus(s):
Bus Details:
ID: B01 | Model: Volvo | MaxSpeed: 110 | Mileage: 8200 | Wheels: 6

--------------------------------------------------------------------

Choose an option: 14
Sort by which parameter? (MaxSpeed/Model/Efficiency): model
Fleet sorted by model:
Boeing737
Swift
Volvo

--------------------------------------------------------------------

Choose an option: 15
Exiting Fleet Management System. Goodbye!