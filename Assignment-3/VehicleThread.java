import vehicles.*;
import interfaces.*;

public class VehicleThread extends Thread {

    private final Vehicle v;
    private volatile boolean paused = false;
    private volatile boolean stopped = false;

    public VehicleThread(Vehicle v) {
        this.v = v;
    }

    @Override
    public void run() {
        while (!stopped) {

            if (paused) {
                sleep(50);
                continue;
            }

            if (v instanceof FuelConsumable_Interface f) {
                try {
                    f.consumeFuel(1);
                } catch (Exception e) {
                    paused = true;
                    continue;
                }
            }

            moveAndUpdate(1);

            sleep(1000); 
        }
    }

    private void moveAndUpdate(int distanceToMove) {
        
        try {
            v.move(distanceToMove); 
        } catch (Exception ignored) {
            return;
        }

        if (distanceToMove > 0) {
            TotalDistance.incrementBy(distanceToMove);
        }
    }
    
    public void pauseVehicle() { paused = true; }
    public void resumeVehicle() { paused = false; }
    public void stopVehicle() { stopped = true; }

    private void sleep(int ms) {
        try { Thread.sleep(ms); } catch (Exception ignored) {}
    }
}