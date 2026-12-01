package Day9;

import java.util.Scanner;

public class T2 {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int days=sc.nextInt();
    System.out.println("years:"+(days/365));
    int remainingdays=days%365;
    System.out.println("remaing weeks:"+remainingdays);
    int remaing=remainingdays/7;
    System.out.println("days:"+days);


  }
  
}
