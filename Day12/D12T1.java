package Day12;


class BankAccount{
   String accountNumber;
   String accountHolderName;
   double balance;

   

   public BankAccount(String accountNumber, String accountHolderName, double balance) {
    this.accountNumber = accountNumber;
    this.accountHolderName = accountHolderName;
    this.balance = balance;
  }
   void deposit(double balance){
      this.balance +=balance;    
   }
   void withDraw(double num){
      if(balance>num){
        balance=balance-num;
        System.out.println("withdraw successful");
      }else{
        System.out.println("money not sufficient");
      }
   }
   void displayBalanace(){
    System.out.println("Balance :"+balance);

   }


}
public class D12T1 {
  public static void main(String[] args) {
    BankAccount obj1= new BankAccount("123456789", "abhi", 200000);
        BankAccount obj2= new BankAccount("123456789", "abhi", 200000);
            BankAccount obj3= new BankAccount("123456789", "abhi", 200000);
                BankAccount obj4= new BankAccount("123456789", "abhi", 200000);


                obj3.displayBalanace();
  }
  
}
