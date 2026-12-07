package Day12;
class DigitalWallet{
  private int id;
  private String name;
  private double balance;
  public DigitalWallet(int id, String name, double balance) {
    this.id = id;
    this.name = name;
    this.balance = balance;
  }
  void addMony(double money){
    if(money>0){
      balance +=money;
      System.out.println("Money added successfully");
    }else{
      System.out.println("Amount is  not valid");
    }
  }

  void makePayment(double amount){
    if(amount<0){
      System.out.println("invalid amount");

    }else if(balance<amount){
      System.out.println("insufficient amount in the account");
    }else{
      balance -=amount;
      System.out.println("Transaction successful");
    }

  }

  void displayDetails(){
    System.out.println("user id:"+id);
    System.out.println("user name:"+name);
    System.out.println("wallet balanace:"+balance);
  }





}
public class D12T11 {
  public static void main(String[] args) {
    DigitalWallet objj = new DigitalWallet(102, "kishu", 32874);
    objj.addMony(392843298);
    objj.makePayment(322983);
    objj.displayDetails();
    
  }
  
}
