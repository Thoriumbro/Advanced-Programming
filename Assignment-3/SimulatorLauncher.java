import vehicles.*;

public class SimulatorLauncher {
    public static void main(String[] args) {
        FleetManager fm = new FleetManager();

        try {
            fm.addVehicle(new Car("C1", "RANGE ROVER", 300, 0, 4));
            fm.addVehicle(new Truck("T1", "TATA 4018", 90, 0, 6));
            fm.addVehicle(new Bus("B1", "TATA 2025", 90, 0, 6));
            fm.addVehicle(new Airplane("A1", "BOEING 787", 90, 0, 6000));
            fm.addVehicle(new CargoShip("W1", "TITANIC", 90, 0, false));
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        SimulatorGUI gui = new SimulatorGUI(fm);
        gui.setVisible(true);
    }
}
