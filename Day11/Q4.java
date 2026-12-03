package Day11;

import java.util.Scanner;

public class Q4 {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);

    int num=sc.nextInt();
    int lastdigit=num%10;
    System.out.println("last digit:"+lastdigit);

    while(num>9){
      num=num/10;
    }
    System.out.println("first number :"+num);


  }
  
}
