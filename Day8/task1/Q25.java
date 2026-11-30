package Day8.task1;

import java.util.Scanner;

public class Q25 {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int num1=sc.nextInt();
    int num2=sc.nextInt();
    int num3=sc.nextInt();

    if(num1<num2 && num1<num3){
      System.out.println("1st number is smaller");
    }else if(num2<num3 && num2<num1){
      System.out.println("2nd number is smaller");
    }else{
      System.out.println("3rd number  is smaller");
    }
  }
}
