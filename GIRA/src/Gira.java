public class Gira {
    private static final int INITIAL_STATIONS = 4;
    private static final int INITIAL_USERS = ;
    private static final int INITIAL_BIKES = ;
    private static final int GROWTH_FACTOR = 2;

    private Station [] stations;
    private int stationCount;
    private Bike [] bikes;
    private int bikeCount;
    private User [] users;
    private int userCount;


    //O sistema é criado inicialmente sem estações, utilizadores ou biciletas
    public Gira() {
        stations = new Station[INITIAL_STATIONS];
        stationCount = 0;
        bikes = new Station[INITIAL_BIKES];
        bikeCount = 0;
        users = new Station[INITIAL_USERS];
        userCount = 0;

    }

    //Procura estações pelo nome
    public int findStationIndex(String name){
        for (int i = 0; i < stationCount; i++){
            if(stations[i].getStationName().equals(name)){
                return i;
            }
        }
        return -1;
    }

    
    //Adiciona uma nova estação ao sistema
    public void addStation(Station station){
        if(stationCount == stations.length){
            Station[] bigger = new Station[stations.length * GROWTH_FACTOR];
            for (int i = 0; i < stationCount; i++){
                bigger[i] = stations[i];
            }
            stations = bigger;
        }
        stations[stationCount] = station;
        stationCount ++;
    }

    //Verifica se 
    public boolean bikeAlreadyExists(String bikeName){
        for (int i = 0; i < bikeCount; i++) {
            if (bikes[i].getId().equals(bikeId)) {
                return true;
            }
        }
        return false;
    }

    //Adiciona 
    public void addBike(String bikeName, int stationIdx) {
        
    }

    
}
