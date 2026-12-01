import jdk.swing.interop.SwingInterOpUtils;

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


    //No caso de comando inválido:
    public static void invalidInput(){
        System.out.println(INVALID);
    }

    /*  Método que executará, em loop, toda o encaminhamento para a operação,
        a partir do comando escolhido pelo utilizador.
        Este método executará até o comando "Exit" ser dado.
        Encontra-se incompleto, devido à falta de classes.
     */
    public static void executeOperation (Scanner in){
        String command;
        do{
            command = in.nextLine();
            switch (command){
                case INSTALL_CMD -> ;
                case ADD_CMD -> ;
                case REGISTER_CMD -> ;
                case PICKUP_CMD -> ;
                case RETURN_CMD -> ;
                case STATION_CMD -> ;
                case PAY_CMD -> ;
                case TOP_CMD -> ;
                default -> invalidInput();
            }


        }while (command.equals(EXIT_CMD));
    }

    public static void main (String[] args){
        Scanner in = new Scanner(System.in);


    }
}
