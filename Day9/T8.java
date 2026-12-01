package Day9;

import java.util.Scanner;

public class T8 {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter quantity:");
    double qun=sc.nextDouble();
    System.out.println("Enter the unit cost:");
    double cost=sc.nextDouble();

    System.out.println("total price:"+(qun*cost));


  }
  
}
