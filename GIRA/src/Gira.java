import javax.sound.midi.MidiFileFormat;

public class Gira {
    private static final int INITIAL_STATIONS = 4;
    private static final int INITIAL_USERS = 4;
    private static final int INITIAL_BIKES = 4;
    private static final int GROWTH_FACTOR = 2;

    private Station [] stations;
    private User[] users;
    private Bike[] bikes;

    private int count;
    private int userCount;
    private int bikeCount;


    //O sistema é criado inicialmente sem estações, utilizadores ou bicicletas
    public Gira() {
        stations = new Station[INITIAL_STATIONS];
        users = new User[INITIAL_USERS];
        bikes = new Bike[INITIAL_BIKES];
        count = 0;
        userCount = 0;
        bikeCount = 0;
    }

    //Retorna os utilizadores com mais viagens concluídas, por ordem
    public User[] getTopUsers(){
        int maxTrips = 0;
        int topCount = 0;
        for (int i = 0; i < userCount; i++){
            int trips = users[i].getTripCount();
            if (trips > maxTrips){
                maxTrips = trips;
                topCount = 1;
            }
            else if (trips == maxTrips){
                topCount++;
            }
        }
        if (maxTrips == 0){
            return new User[0];
        }
        User[] top = new User[topCount];
        int next = 0;
        for (int i = 0; i < userCount; i++){
            if (users[i].getTripCount() == maxTrips){
                top[next++] = users[i];
            }
        }
        sortTopUsers(top);
        return top;
    }

    //Retorna o utilizador no índice dado (Pre: 0 <= index && index < userCount)
    public User getUser(int index){
        return users[index];
    }

    //Retorna a estação no índice dado (Pre: 0 <= index < count)
    public Station getStation(int index){
        return stations[index];
    }

    //Procura estações pelo nome (Pre: name != null)
    public int findStationIndex(String name){
        for (int i = 0; i < count; i++){
            if(stations[i].getStationName().equals(name)){
                return i;
            }
        }
        return -1;
    }

    //Procura utilizadores pelo nome (Pre: name != null)
    public int findUserIndex(String name){
        for(int i = 0; i < userCount; i++){
            if (users[i].getUserName().equals(name)) {
                return i;
            }
        }
        return -1;
    }


    //Procura bicicletas pelo identificador (Pre: id != null)
    public int findBikeIndex(String id){
        for (int i = 0; i < bikeCount; i++){
            if (bikes[i].getBikeId().equals(id)){
                return i;
            }
        }
        return -1;
    }


    //Compara pelo total de minutos e, em caso de empate, pelo nome
    private boolean comesBefore(User first, User second){
            if (first.getTotalMinutes() == second.getTotalMinutes()){
                return first.getUserName().compareTo(second.getUserName()) < 0;
            }
            return first.getTotalMinutes() > second.getTotalMinutes();
    }


    /*Adiciona uma estação ao sistema, aumentando o array se este estiver cheio
    (Pre: station != null e estação ainda não existente) */
    public void addStation(Station station){
        if(count == stations.length){
            Station[] bigger = new Station[stations.length * GROWTH_FACTOR];
            for (int i = 0; i < count; i++){
                bigger[i] = stations[i];
            }
            stations = bigger;
        }
        stations[count] = station;
        count ++;
    }


    /*Adiciona um utilizador ao sistema, aumentando o array se este estiver cheio
    (Pre: user != null e utilizador ainda não existente) */
    public void addUser(User user){
        if (userCount == users.length){
            User[] bigger = new User[users.length * GROWTH_FACTOR];
            for (int i = 0; i < userCount; i++){
                bigger[i] = users[i];
            }
            users = bigger;
        }
        users[userCount] = user;
        userCount++;
    }


    /*Adiciona uma bicicleta ao sistema e coloca-a numa doca da estação
    (Pre: bike != null, identificador único e estação do sistema com uma doca livre) */
    public void addBike(Bike bike, Station station){
        if (bikeCount == bikes.length){
            Bike[] bigger = new Bike[bikes.length * GROWTH_FACTOR];
            for (int i = 0; i < bikeCount; i++){
                bigger[i] = bikes[i];
            }
            bikes = bigger;
        }
        bikes[bikeCount] = bike;
        bikeCount++;
        station.addBike(bike);
    }


    //Ordena o top por minutos de viagem, por ordem decrescente. Em caso de empate, ordena por ordem alfabética
    private void sortTopUsers(User[] top){
        for (int i = 0; i < top.length - 1; i++){
            int best = i;
            for (int j = i + 1; j < top.length; j++){
                if (comesBefore(top[j], top[best])){
                    best = j;
                }
            }
            User temp = top[i];
            top[i] = top[best];
            top[best] = temp;
        }
    }

}