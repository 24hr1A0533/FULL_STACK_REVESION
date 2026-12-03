package Day11;

import java.util.Scanner;

public class Q1 {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter cost :");
    int num=sc.nextInt();
    System.out.println("Eneter the profit percentage:");
    double nums=sc.nextDouble();
    double totalProfit=(num*nums/100);

    System.out.println("selling cost :"+(totalProfit+num));
  }
  
}
