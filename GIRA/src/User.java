public class User {

  private String userName;
  private int balance;
  private Bike ridingBike;
  private int rideStartedAt;
  private int tripCount;
  private int totalMinutes;


  public User(String name, int balance) {
    this.userName = name;
    this.balance = balance;
  }

  public Bike getRidingBike(){
    return ridingBike;
  }

  // retorna o nome de utilizador
  public String getUserName() {
    return userName;
  }


  //retorna o saldo do utilizador
  public int getBalance() {
    return balance;
  }

  public int getRideStartedAt(){
    return rideStartedAt;
  }

  public int getTripCount(){
    return tripCount;
  }

  public int getTotalMinutes(){
    return totalMinutes;
  }

  public boolean isRiding(){
    return ridingBike != null;
  }

  public void addBalance(int amount){
    balance += amount;
  }

  public void startRide(Bike bike, int timestamp){
    bike.startRide(timestamp);
    ridingBike = bike;
    rideStartedAt = timestamp;
  }

  public void finishRide(int duration, int cost){
    balance -= cost;
    tripCount++;
    totalMinutes += duration;
    ridingBike = null;
  }

}