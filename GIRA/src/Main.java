import java.sql.SQLOutput;
import java.util.Scanner;

//Biblioteca semi-temporária. Incerto se será necessário, mas existe no enunciado.
import java.lang.Math;

public class Main {

    //Strings correspondentes aos comandos reconhecidos pelo Scanner
    public static final String EXIT_CMD = "exit";
    public static final String INSTALL_CMD = "install";
    public static final String ADD_CMD = "add";
    public static final String REGISTER_CMD = "register";
    public static final String PICKUP_CMD = "pickup";
    public static final String RETURN_CMD = "return";
    public static final String STATION_CMD = "station";
    public static final String PAY_CMD = "pay";
    public static final String TOP_CMD = "top";
    public static final String INVALID = "Invalid command.";

    public static final String EXIT_MSG = "Application exited.";

    //Processa o comando para adicionar uma bicileta a uma estação
    public static void setInstallCmd(Scanner in, Gira gira){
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

    public static void setAddCmd(Scanner in){

    }

    public static void setRegisterCmd(Scanner in){

    }

    public static void setPickupCmd(Scanner in){

    }

    public static void setReturnCmd(Scanner in){

    }

    public static void setStationCmd(Scanner in){

    }

    public static void setPayCmd(Scanner in){

    }

    public static void setTopCmd(Scanner in){

    }

    //No caso de comando inválido:
    public static void invalidInput(){
        System.out.println(INVALID);
    }

    /*  Método que executará, em loop, toda o encaminhamento para a operação,
        a partir do comando escolhido pelo utilizador.
        Este método executará até o comando "Exit" ser dado.
        Encontra-se incompleto, devido à falta de classes.
     */
    public static void executeOperation (Scanner in, Gira gira){
        String command;
        do{
            command = in.next();
            switch (command){
                case INSTALL_CMD -> setInstallCmd(in, gira);
                case ADD_CMD -> setAddCmd(in);
                case REGISTER_CMD -> setRegisterCmd(in);
                case PICKUP_CMD -> setPickupCmd(in);
                case RETURN_CMD -> setReturnCmd(in);
                case STATION_CMD -> setStationCmd(in);
                case PAY_CMD -> setPayCmd(in);
                case TOP_CMD -> setTopCmd(in);
                case EXIT_CMD -> {}
                default -> invalidInput();
            }
            in.nextLine();
        }while (!command.equals(EXIT_CMD));
        System.out.println(EXIT_MSG);
    }

    //Converter para cêntimos
    private static String convertCents(int cents) {
    }


    public static void main (String[] args){
        Scanner in = new Scanner(System.in);
        Gira gira = new Gira();
        executeOperation(in, gira);

    }
}
