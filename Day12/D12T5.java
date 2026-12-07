package Day12;
class Product{
  int productId;
  String productName;
  double price;
  double quantity;
  
  public Product(int productId, String productName, double price, double quantity) {
    this.productId = productId;
    this.productName = productName;
    this.price = price;
    this.quantity = quantity;
  }

  void display(){
    double totalcost=(quantity*price);
    double discount=0;
    if(quantity>=10){
      discount=totalcost*10/100;
    }else if(quantity>=5) {
      discount=totalcost*5/100;
    }
    System.out.println("bill:");
    System.out.println("product id:"+productId);
    System.out.println("product Name:"+productName  );
    System.out.println("quantity:"+quantity );
    System.out.println("total cost:"+totalcost);
    System.out.println("After discount:"+(totalcost-discount));

  }

}
public class D12T5 {
  public static void main(String[] args) {
    Product obj = new Product(101, "kishu", 9247, 12);

    obj.display();
    System.out.println();
    Product obj2=new Product(102, "slkdjf", 28, 12);

    obj2.display();

  }
  
}
