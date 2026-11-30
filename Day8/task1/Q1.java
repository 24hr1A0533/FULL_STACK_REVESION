package Day8.task1;

import java.util.Scanner;

public class Q1 {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int num=sc.nextInt();
    String result=num%2==0?"even number":"odd number";
    System.out.println(result);
  }
  
}
