package Day12;
class ATM{
  long accountNumber=239878348;
  private int pin=1234;
  double availableBalanace=9487983;

  public ATM(int accountNumber, int pin, double availableBalanace) {
    this.accountNumber = accountNumber;
    this.pin = pin;
    this.availableBalanace = availableBalanace;
  }

  void balanaceQuery(int pins){
    if(pins ==pin){
      System.out.println("Balanace:"+availableBalanace);
    }else{
      System.out.println("Enter the valid pin");
    }

  }
  void cashWithdraw(int pins,int amount){
    if(pin ==pins){
      if(amount<availableBalanace){
        availableBalanace=availableBalanace-amount;
        System.out.println("Cash withdraw successful");
      }

    }else{
      System.out.println("Enter the valid pin ");
    }

  }

  



}
public class D12T7 {
  public static void main(String[] args) {
    ATM obj=new ATM(129833298, 12340, 9348783);
    obj.balanaceQuery(12340);
    obj.cashWithdraw(12340, 3276);

  }
  
}

