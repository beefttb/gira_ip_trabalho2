public class Station {

    private static final int MIN_BATTERY = 20;

    private String stationName;
    private int stationCapacity;
    private int occupiedNum;
    private Bike [] bikeArray;

    //Cria a estação (Pre: name != null e capacity > 0)
    public Station (String name, int capacity){
        this.stationName = name;
        this.stationCapacity = capacity;
        occupiedNum = 0;
        bikeArray = new  Bike [capacity] ;
    }


    //Retorna a bicicleta no índice dado (Pre: 0 <= index && index < occupiedNum)
    public Bike getBike(int index){
        return bikeArray[index];
    }


    //Retira a bicicleta com mais bateria, tendo esta pelo menos 20%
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

    //Retorna o nome da estação
    public String getStationName(){
        return stationName;
    }

    //Retorna o número total de docas
    public int getStationCapacity(){
        return stationCapacity;
    }

    //Retorna o número de docas ocupadas
    public int getOccupiedNum(){
        return occupiedNum;
    }


    //Compara pela bateria no instante dado e, em caso de empate, pelo identificador
    private boolean comesBefore(Bike first, Bike second, int timestamp){
        int firstBattery = first.getBatteryAt(timestamp);
        int secondBattery = second.getBatteryAt(timestamp);
        if (firstBattery == secondBattery){
            return first.getBikeId().compareTo(second.getBikeId()) < 0;
        }
        return firstBattery > secondBattery;
    }


    //Coloca a bicicleta numa doca livre (Pre: bike != null e occupiedNum < stationCapacity)
    public void addBike(Bike bike){
        bikeArray[occupiedNum] = bike;
        occupiedNum++;
    }

    //Ordena as bicicletas pela bateria, por ordem decrescente. Em caso de empate, ordena pelo identificador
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
