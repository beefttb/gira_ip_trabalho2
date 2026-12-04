public class Bike {
    public static final int MAX_BATTERY = 100;
    public static final int MIN_PICKUP_BATTERY = 20;
    private static final int MINUTES_PER_BATTERY_DROP = 5;
    private String bikeId;
    private int battery;
    private int lastParkTime;

 //Cria uma nova bicicleta com bateria a 100%, no minuto 0
 public Bike(String bikeId) {
     this.bikeId = bikeId;
     this.battery = MAX_BATTERY;
     this.lastParkTime = 0;
 }
 
 //Retorna o identificador da bicicleta
 public String getBikeId() {
     return bikeId;
 }

 //Calcula a bateria atual da bicicleta enquanto está estacionada num dado instante
 public int getBatteryAt(int currentTime) {
     int recharged = currentTime - lastParkTime;
     return Math.min(MAX_BATTERY, battery + recharged);
 }

 //Atualiza a bateria no momento em que a bicicleta é levantada
 public void pickUp(int pickupTime) {
     this.battery = getBatteryAt(pickupTime);
 }
    
 //Atualiza a bateria após uma viagem e regista o instante de estacionamento
 public void returnBike(int duration, int returnTime) {
     int consumption = duration / MINUTES_PER_BATTERY_DROP;
     this.battery = Math.max(0, this.battery - consumption);
     this.lastParkTime = returnTime;
 }
    
}
