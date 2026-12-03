package Day11;

import java.util.Scanner;

public class Q11 {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("enter a number to find fibonice series:");
    int num=sc.nextInt();
    int a=0;
    int b=1;
    int c;
    for(int i=1;i<num;i++){
      System.out.print(a+" ");
      c=a+b;
      a=b;
      b=c;

    }

  }
  
}
