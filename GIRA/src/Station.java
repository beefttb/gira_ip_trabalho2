public class Station {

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

    public String getStationName(){
        return stationName;
    }
}
