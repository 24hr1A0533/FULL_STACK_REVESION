package Day12;
class MobileRecharge{
  String number;
  String operator;
  double rechareAmount;
  String validity;
  boolean valid;
  public MobileRecharge(String number, String operator, double rechareAmount, String validity) {
    this.number = number;
    this.operator = operator;
    this.rechareAmount = rechareAmount;
    this.validity = validity;
  }
  void check(){
    if(number.length()==10){
      System.out.println("Valid number ");
      valid=true;
    }
    else{
      System.out.println("invalid number");
    }
  }
  void recharge(int rechareAmount, String valididty){
    if(valid){
      if(rechareAmount>=0){
        System.out.println("recharge is sccessful");
        this.rechareAmount=rechareAmount;
        this.validity=validity;

      }else{
        System.out.println("invalid amount");
      }
    }else{
      System.out.println("invalid number");
    }

  }


    void displayRechargeDetails(){
      System.out.println("mobile number:"+number);
      System.out.println("operator:"+operator);
      System.out.println("recharge amount:"+rechareAmount);
      System.out.println("validity:"+validity);


    }

  

  


}
public class D12T9 {
  public static void main(String[] args) {

    MobileRecharge obj = new MobileRecharge("9550963374", "jio", 349, "28");
    obj.check();
    obj.recharge(349, "29");
    obj.displayRechargeDetails();
    
  }
  
}
