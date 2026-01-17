import java.util.concurrent.locks.ReentrantLock; 

public class TotalDistance {

    private static volatile int distance = 0;
    private static boolean sync = false;
    
    private static final ReentrantLock lock = new ReentrantLock(); 

    public static void setSync(boolean value) {
        sync = value;
    }

    public static void reset() {
        distance = 0;
    }
    
    private static void sleep(int ms) {
        try { Thread.sleep(ms); } catch (Exception ignored) {}
    }

    public static void incrementBy(int val) {
        if (sync) {
            lock.lock(); 
            try {
                sleep(2); 
                distance += val; 
            } finally {
                lock.unlock();
            }
        } else {
            int temp = distance; 
            Thread.yield();
            sleep(2 + (int)(Math.random() * 10)); 
            distance = temp + val;
        }
    }

    public static int get() {
        return distance;
    }
}