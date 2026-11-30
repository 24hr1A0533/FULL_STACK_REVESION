package Day8.task1;
class Product{
  int productid=101;
  String productName="Mobile";
  int price=20000;
  public Product(int productid, String productName, int price) {
    this.productid = productid;
    this.productName = productName;
    this.price = price;
  }
  public int getProductid() {
    return productid;
  }
  public void setProductid(int productid) {
    this.productid = productid;
  }
  public String getProductName() {
    return productName;
  }
  public void setProductName(String productName) {
    this.productName = productName;
  }
  public int getPrice() {
    return price;
  }
  public void setPrice(int price) {
    this.price = price;
  }
  
  void display(){
    System.out.println(productName+" : "+productid+" : "+price);
  }
  

}
public class Q37 {
  public static void main(String[] args) {
    Product obj=new Product(101, "Book", 2000);
    obj.display();
    
  }
  
}
