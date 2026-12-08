package Day13;

public class T18 {
  public static void main(String[] args) {
    int nums=2222;
    int product=1;
    int digit;
    while(nums>0){
      digit=nums%10;
      product *=digit;
      nums =nums/10;
    }
    System.out.println("product:"+product);
  }
  
}
