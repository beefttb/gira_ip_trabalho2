public class Bike {

    private static final int FULL_BATTERY = 100;
    private static final int MINUTES_PER_BATTERY_POINT = 5;
    private String bikeId;
    private int battery;
    private int parkedAt;


    public Bike (String id){
        this.bikeId = id;
        battery = FULL_BATTERY;
        parkedAt = 0;
    }

    public String getBikeId(){
        return bikeId;
    }

    public int getBatteryAt(int timestamp){
        return battery + Math.min(FULL_BATTERY - battery, timestamp - parkedAt);
    }

    public void startRide(int timestamp){
        battery = getBatteryAt(timestamp);
    }

    public void finishRide(int duration, int timestamp){
        battery = Math.max(0, battery - duration / MINUTES_PER_BATTERY_POINT);
        parkedAt = timestamp;
    }
}
