package Day11;

import java.util.Scanner;

public class Q8 {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in); 
    double principle=sc.nextInt();
    double rate=sc.nextInt();
    double time=sc.nextInt();

    double simpleintrest=(principle+rate+time)/100;
    System.out.println("Simple intrest:"+simpleintrest);
    System.out.println("repayment amount:"+(simpleintrest+principle));
  }
  
}
