public class User {

  private String userName;
  private int balance;
  private Bike ridingBike;
  private int rideStartedAt;
  private int tripCount;
  private int totalMinutes;


  //Cria o utilizador (Pre: name != null e balance >= 0)
  public User(String name, int balance) {
    this.userName = name;
    this.balance = balance;
  }


  //Retorna a bicicleta em uso
  public Bike getRidingBike(){
    return ridingBike;
  }


  //Retorna o nome de utilizador
  public String getUserName() {
    return userName;
  }


  //Retorna o saldo do utilizador, em cêntimos
  public int getBalance() {
    return balance;
  }


  //Retorna o momento do início da viagem
  public int getRideStartedAt(){
    return rideStartedAt;
  }


  //Retorna o número de viagens concluídas
  public int getTripCount(){
    return tripCount;
  }

  //Retorna o total de minutos das viagens concluídas
  public int getTotalMinutes(){
    return totalMinutes;
  }

  //Verifica se o utilizador tem uma viagem em curso
  public boolean isRiding(){
    return ridingBike != null;
  }


  //Adiciona o valor (em cêntimos) ao saldo (Pre: amount > 0)
  public void addBalance(int amount){
    balance += amount;
  }


  //Guarda a bicicleta e o instante em que começou a viagem (Pre: bike != null, !isRiding, e timestamp válido)
  public void startRide(Bike bike, int timestamp){
    bike.startRide(timestamp);
    ridingBike = bike;
    rideStartedAt = timestamp;
  }


  //Cobra a viagem (em cêntimos), conta a viagem e desbloqueia a bicicleta (Pre: isRiding(), duration > 0 e cost > 0)
  public void finishRide(int duration, int cost){
    balance -= cost;
    tripCount++;
    totalMinutes += duration;
    ridingBike = null;
  }

}