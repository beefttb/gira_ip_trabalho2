public class Station {

    private static final int MIN_BATTERY = 20;

    private String stationName;
    private int stationCapacity;
    private int occupiedNum;
    private Bike [] bikeArray;

    public Station (String name, int capacity){
        this.stationName = name;
        this.stationCapacity = capacity;
        occupiedNum = 0;
        bikeArray = new  Bike [capacity] ;
    }

    public Bike getBike(int index){
        return bikeArray[index];
    }

    public Bike takeAvailableBike(int timestamp){
        int best = -1;
        for (int i = 0; i < occupiedNum; i++){
            if (best == -1 || comesBefore(bikeArray[i], bikeArray[best], timestamp)){
                best = i;
            }
        }
        if (best == -1 || bikeArray[best].getBatteryAt(timestamp) < MIN_BATTERY){
            return null;
        }
        Bike bike = bikeArray[best];
        occupiedNum--;
        bikeArray[best] = bikeArray[occupiedNum];
        bikeArray[occupiedNum] = null;
        return bike;
    }

    public String getStationName(){
        return stationName;
    }

    public int getStationCapacity(){
        return stationCapacity;
    }

    public int getOccupiedNum(){
        return occupiedNum;
    }

    private boolean comesBefore(Bike first, Bike second, int timestamp){
        int firstBattery = first.getBatteryAt(timestamp);
        int secondBattery = second.getBatteryAt(timestamp);
        if (firstBattery == secondBattery){
            return first.getBikeId().compareTo(second.getBikeId()) < 0;
        }
        return firstBattery > secondBattery;
    }

    public void addBike(Bike bike){
        bikeArray[occupiedNum] = bike;
        occupiedNum++;
    }

    public void sortBikes(int timestamp){
        for (int i = 0; i < occupiedNum - 1; i++){
            int best = i;
            for (int j = i + 1; j < occupiedNum; j++){
                if (comesBefore(bikeArray[j], bikeArray[best], timestamp)){
                    best = j;
                }
            }
            Bike temp = bikeArray[i];
            bikeArray[i] = bikeArray[best];
            bikeArray[best] = temp;
        }
    }
}
