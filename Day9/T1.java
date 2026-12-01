package Day9;

import java.util.Scanner;

public class T1 {
  public static void main(String[] args) {
    Scanner sc= new Scanner(System.in);
    int price=sc.nextInt();
    int dis=10;
    double amount=(price*dis)/100;
 
    System.out.println("total amount:"+(amount-price));
  }
  
}
