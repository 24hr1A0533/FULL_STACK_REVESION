package Day11;

import java.util.Scanner;

public class Q15 {
  public static void main(String[] args) {
    Scanner sc= new Scanner(System.in);
    int num=sc.nextInt();
    if(num>0){
      System.out.println("positive number");
    }else if(num<0){
      System.out.println("Negative number");

    }else{
      System.out.println("Zero");
    }
  }
  
}
