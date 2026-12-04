public class User {

  private String userName;
  private int balance;


  public User(String name, int balance) {
    this.userName = name;
    this.balance = balance;
  }

  // retorna o nome de utilizador
  public String getName() {
    return userName;
  }


  //retorna o saldo do utilizador
  public int getBalance() {
    return balance;
  }

}