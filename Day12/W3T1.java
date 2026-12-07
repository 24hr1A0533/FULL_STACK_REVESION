package Day12;

import java.util.Scanner;

public class W3T1 {
  public static void main(String[] args) {

    double subtotal=0;
    double discount=0;
    Scanner sc=new Scanner(System.in);
    for(int i=1;i<=5;i++){
    System.out.println("Enter the price:");
    double price=sc.nextDouble();
    System.out.println("Enter the Quantity:");
    int quantity=sc.nextInt();
    subtotal +=price*quantity;

    }
    double GST=subtotal *10/100;
    if(subtotal>3000){
    discount=subtotal*5/100;
    }

    System.out.println("total bill:"+(subtotal+GST-discount));

  
  }
  
}
