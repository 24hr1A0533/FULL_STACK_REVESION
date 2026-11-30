package Day8.task1;

abstract class Product00{
  int productid=101;
  String productName="Mobile";
  int price=20000;
  abstract void calculateDiscount();
}

class Electronics extends Product00{
  int discount=(price*10)/100;
  @Override
  void calculateDiscount() {
    System.out.println("actual price "+price);
    System.out.println("discount amount :"+discount);
    System.out.println("final amount :"+(price-discount));
    
  }
}
public class Q38 {
  public static void main(String[] args) {
    Electronics obj = new Electronics();
    obj.calculateDiscount();
  }
  
}
