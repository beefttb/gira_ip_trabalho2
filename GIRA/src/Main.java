import java.util.Scanner;
import java.lang.Math;

public class Main {

    //Strings correspondentes aos comandos reconhecidos pelo Scanner
    private static final String EXIT_CMD = "exit";
    private static final String INSTALL_CMD = "install";
    private static final String ADD_CMD = "add";
    private static final String REGISTER_CMD = "register";
    private static final String PICKUP_CMD = "pickup";
    private static final String RETURN_CMD = "return";
    private static final String STATION_CMD = "station";
    private static final String PAY_CMD = "pay";
    private static final String TOP_CMD = "top";
    private static final String INVALID = "Invalid command.";

    private static final String EXIT_MSG = "Application exited.";

    private static final int MIN_BALANCE = 100;
    private static final int TRIP_BLOCK_MINUTES = 45;
    private static final int TRIP_BLOCK_COST = 100;

    //Conversão de cêntimos para Euros
    private static String convert2Euros(int cents){
        String sign = "";
        if(cents < 0){
            sign = "-";
        }

        int euros = Math.abs(cents / 100);
        int remainder = Math.abs(cents % 100);
        if (remainder < 10){
            return sign + euros + ".0" + remainder;
        }
        return sign + euros + "." + remainder;
    }


    //Instala uma nova estação, caso o nome e a capacidade estejam dentro das normas pretendidas
    private static void setInstallCmd(Scanner in, Gira gira){
        String name = in.next();
        int capacity = in.nextInt();

        if (gira.findStationIndex(name) != -1){
            System.out.println("Station "+name+" already exists.");
        }
        else if (capacity <= 0){
            System.out.println("Station "+name+" cannot be created with "+capacity+" docking stations.");
        }
        else {
            gira.addStation(new Station(name, capacity));
            System.out.println("Station " + name + " is available with " + capacity + " docking stations.");
        }
    }


    //Adiciona uma bicicleta a uma estação, tendo esta docas livres
    private static void setAddCmd(Scanner in, Gira gira){
        String id = in.next();
        String name = in.next();
        int index = gira.findStationIndex(name);

        if (gira.findBikeIndex(id) != -1){
            System.out.println("Bike " + id + " already exists.");
        }
        else if (index == -1){
            System.out.println("Station " + name + " not found.");
        }
        else {
            Station station = gira.getStation(index);
            if (station.getOccupiedNum() == station.getStationCapacity()){
                System.out.println("Station " + name + " does not have available docks.");
            }
            else {
                gira.addBike(new Bike(id), station);
                System.out.println("Station " + name + " now has bike " + id + " in one of its docking stations.");
            }

        }
    }


    //Regista um novo utilizador
    private static void setRegisterCmd(Scanner in, Gira gira){
        String name = in.next();
        int balance = in.nextInt();

        if (gira.findUserIndex(name) != -1){
            System.out.println("User " + name + " already registered.");
        }
        else {
            if (balance < 0){
                balance = 0;
            }
            gira.addUser(new User(name, balance));
            System.out.println("User "+name+" successfully registered with balance "+convert2Euros(balance)+" euros.");
        }
    }


    /* Lê o levantamento, verifica a existência do utilizador e a estação,
    e chama o método pickupAt para concluir a operação */
    private static void setPickupCmd(Scanner in, Gira gira){
        String userName = in.next();
        String stationName = in.next();
        int timestamp = in.nextInt();
        int userIndex = gira.findUserIndex(userName);
        int stationIndex = gira.findStationIndex(stationName);

        if (userIndex == -1){
            System.out.println("User " + userName + " not registered.");
        }
        else if (stationIndex == -1){
            System.out.println("Station " + stationName + " not found.");
        }
        else {
            pickupAt(gira.getUser(userIndex), gira.getStation(stationIndex), timestamp);
        }
    }


    //Após setPickupCmd, verifica se o utilizador pode levantar uma bicicleta e inicia a viagem
    private static void pickupAt(User user, Station station, int timestamp){
        if (user.isRiding()){
            System.out.println("User " + user.getUserName() + " already riding.");
        }
        else if (user.getBalance() < MIN_BALANCE){
            System.out.println("Insufficient balance.");
        }
        else {
            Bike bike = station.takeAvailableBike(timestamp);
            if (bike == null){
                System.out.println("No bike available.");
            }
            else {
                user.startRide(bike, timestamp);
                System.out.println("Bike " + bike.getBikeId() + " unlocked.");
            }
        }
    }


    /* Lê a devolução, verifica a existência do utilizador e da estação,
    e chama o método returnAt para concluir a operação */
    private static void setReturnCmd(Scanner in, Gira gira){
        String userName = in.next();
        String stationName = in.next();
        int timestamp = in.nextInt();
        int userIndex = gira.findUserIndex(userName);
        int stationIndex = gira.findStationIndex(stationName);

        if (userIndex == -1){
            System.out.println("User " + userName + " not registered.");
        }
        else if (stationIndex == -1){
            System.out.println("Station " + stationName + " not found.");
        }
        else {
            returnAt(gira.getUser(userIndex), gira.getStation(stationIndex), timestamp);
        }
    }


    //Após setReturnCmd, verifica se a devolução é possível, estaciona a bicicleta e cobra a viagem
    private static void returnAt(User user, Station station, int timestamp){
        if (!user.isRiding()){
            System.out.println("User " + user.getUserName() + " is not riding.");
        }
        else if (station.getOccupiedNum() == station.getStationCapacity()){
            System.out.println("Station " + station.getStationName() + " is full.");
        }
        else {
            int duration = timestamp - user.getRideStartedAt();
            int blocks = 1 + (duration -1) / TRIP_BLOCK_MINUTES;
            int cost = blocks * TRIP_BLOCK_COST;

            Bike bike = user.getRidingBike();
            bike.finishRide(duration, timestamp);
            station.addBike(bike);
            user.finishRide(duration, cost);
            System.out.println("Bike returned. Cost: " + convert2Euros(cost) + " euros.");
        }
    }


    //Revela a ocupação de uma estação e a bateria de cada bicicleta desta no instante dado
    private static void setStationCmd(Scanner in, Gira gira){
        String name = in.next();
        int timestamp = in.nextInt();
        int index = gira.findStationIndex(name);

        if (index == -1){
            System.out.println("Station " + name + " not found.");
        }
        else {
            Station station = gira.getStation(index);
            int occupied = station.getOccupiedNum();
            if (occupied == 0){
                System.out.println("Station " + name + " has no bikes.");
            }
            else {
                System.out.println(name + ": " + occupied + "/" + station.getStationCapacity() + " docks occupied.");
                station.sortBikes(timestamp);
                for (int i = 0; i < occupied; i++){
                    Bike bike = station.getBike(i);
                    System.out.println(bike.getBikeId() + ", " + bike.getBatteryAt(timestamp) + "%.");
                }
            }
        }
    }


    //Carrega o saldo de um utilizador
    private static void setPayCmd(Scanner in, Gira gira){
        String name = in.next();
        int amount = in.nextInt();
        int index = gira.findUserIndex(name);

        if (index == -1){
            System.out.println("User " + name + " not registered.");
        }
        else if (amount <= 0){
            System.out.println("Invalid amount " + convert2Euros(amount) + " euros.");
        }
        else {
            User user = gira.getUser(index);
            user.addBalance(amount);
            System.out.println(name + " has a balance of " + convert2Euros(user.getBalance()) + " euros.");
        }
    }


    //Revela os utilizadores com mais viagens concluídas
    private static void setTopCmd(Scanner in, Gira gira){
        User[] top = gira.getTopUsers();
        if (top.length == 0){
            System.out.println("No trips registered.");
        }
        else {
            for (int i = 0; i < top.length; i++){
                User user = top[i];
                System.out.println(user.getUserName()+", "+user.getTripCount()+", "+user.getTotalMinutes()+" minutes.");
            }
        }
    }

    //No caso de comando inválido:
    private static void invalidInput(){
        System.out.println(INVALID);
    }



    /* Método que executará, em loop, todo o encaminhamento para a operação,
    a partir do comando escolhido pelo utilizador.
    Este método executará até o comando "Exit" ser dado. */
    private static void executeOperation (Scanner in, Gira gira){
        String command;
        do{
            command = in.next();
            switch (command){
                case INSTALL_CMD -> setInstallCmd(in, gira);
                case ADD_CMD -> setAddCmd(in, gira);
                case REGISTER_CMD -> setRegisterCmd(in, gira);
                case PICKUP_CMD -> setPickupCmd(in, gira);
                case RETURN_CMD -> setReturnCmd(in, gira);
                case STATION_CMD -> setStationCmd(in, gira);
                case PAY_CMD -> setPayCmd(in, gira);
                case TOP_CMD -> setTopCmd(in, gira);
                case EXIT_CMD -> {}
                default -> invalidInput();
            }
            in.nextLine();
        }while (!command.equals(EXIT_CMD));
        System.out.println(EXIT_MSG);
    }

    public static void main (String[] args){
        Scanner in = new Scanner(System.in);
        Gira gira = new Gira();
        executeOperation(in, gira);

    }
}
