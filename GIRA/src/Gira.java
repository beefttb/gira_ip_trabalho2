public class Gira {
    private static final int INITIAL_STATIONS = 4;
    private static final int GROWTH_FACTOR = 2;

    private Station [] stations;
    private int count;
    private Station [] stations;
    private int count;
    private Station [] stations;
    private int count;


    //O sistema é criado inicialmente sem estações
    public Gira() {
        stations = new Station[INITIAL_STATIONS];
        stationCount = 0;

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
}
