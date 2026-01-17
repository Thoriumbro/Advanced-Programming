Fleet Highway Simulator

1. Steps to Compile, Run, and Test

Requirements:
- Java 17 or later
- Project structure with packages: vehicles.*, interfaces.*
- Source files: SimulatorGUI.java, VehicleThread.java, TotalDistance.java, FleetManager.java, Main.java

Compilation:
> javac interfaces/*.java vehicles/*.java *.java

Execution:
> java SimulatorLauncher

Testing:
1. Open the GUI window
2. Press Refuel to refill fuel-based vehicles
3. Click Start to begin the simulation
4. Use Pause, Resume, and Stop buttons to control vehicle threads
5. Toggle Sync ON/OFF to test synchronized vs unsynchronized distance updates
6. Observe real-time updates of vehicle mileage, fuel, and total highway distance

2. Design Overview and GUI Layout

- Simulates a fleet of vehicles moving on a highway
- Each vehicle runs in a separate thread with mileage and fuel tracking
- GUI built using Swing

GUI Layout:
- Top bar: Displays total highway distance
- Center area: Text area listing each vehicle’s icon, ID, mileage, and fuel level
- Bottom bar: Buttons - Start, Pause, Resume, Stop, Refuel, Sync ON/OFF

3. Simulation Thread Control

- Each vehicle is controlled by a VehicleThread
- Buttons modify thread states via flags
  Start: Creates and starts all threads
  Pause: Pauses all threads
  Resume: Resumes paused threads
  Stop: Stops threads permanently
  Refuel: Refuels fuel-based vehicles and resumes them
  Sync ON/OFF: Toggles synchronized/unsynchronized distance updates

Thread behavior:
- Loop until stopped
- Check paused → sleep if true
- Consume fuel if applicable
- Move vehicle and update TotalDistance
- Sleep to control simulation speed

4. Race Condition and Synchronization Fix

Problem:
- Multiple threads updated shared TotalDistance simultaneously
- Caused lost increments and inconsistent highway distance

Fix:
- Used basic Reentrant Locks
- Added synchronized access when sync is enabled
- GUI allows toggling Sync ON/OFF
- Ensures correct and consistent total distance

Effect:
- Highway distance increments correctly
- No lost updates
- Demonstrates importance of thread synchronization

5. GUI Thread-Safety
- The volatile keyword guarantees visibility. It ensures that every time a thread reads the distance variable, it reads the value directly from the main memory, not from a stale CPU cache.
- Using javax.swing.Timer ensures periodic updates safely
- Avoid direct modifications of Swing components from other threads
