public class Bike {

    private static final int FULL_BATTERY = 100;
    private static final int MINUTES_PER_BATTERY_POINT = 5;
    private String bikeId;
    private int battery;
    private int parkedAt;


    //Cria a bicicleta (Pre: id != null)
    public Bike (String id){
        this.bikeId = id;
        battery = FULL_BATTERY;
        parkedAt = 0;
    }


    //Retorna o identificador da bicicleta
    public String getBikeId(){
        return bikeId;
    }

    /* Calcula a bateria no instante indicado, e soma 1% à bateria até aos 100%
    (Pre: bicicleta estacionada e timestamp >= parkedAt)*/
    public int getBatteryAt(int timestamp){
        return battery + Math.min(FULL_BATTERY - battery, timestamp - parkedAt);
    }

    /*Guarda a bateria da bicicleta no momento do levantamento
    (Pre: bicicleta estacionada e timestamp >= parkedAt) */
    public void startRide(int timestamp){
        battery = getBatteryAt(timestamp);
    }

    /* Desconta 1% de bateria por cada 5 minutos, até 0%. Guarda o instante da devolução
    (Pre: viagem em curso e duration > 0)*/
    public void finishRide(int duration, int timestamp){
        battery = Math.max(0, battery - duration / MINUTES_PER_BATTERY_POINT);
        parkedAt = timestamp;
    }
}
