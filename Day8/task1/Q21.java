package Day8.task1;

import java.util.Scanner;

public class Q21 {
  public static void main(String[] args) {
    Scanner sc =new Scanner(System.in);
    int year=sc.nextInt();

    if(year%400==0 || (year%4==0 && year%100!=0)){
      System.out.println("leaf year");
    }else{
      System.out.println("not a leaf year");
    }

  }
  
}
