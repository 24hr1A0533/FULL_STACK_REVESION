package Day8.task1;

import java.util.Scanner;

public class Q34 {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("enter a operator to perforam an action");
    char ch=sc.nextLine().charAt(0);
    System.out.println("enter two numbers");
    int num1=sc.nextInt();
    int num2=sc.nextInt();
    switch(ch){
      case '+' -> System.out.println(num1+num2);
      case '-' -> System.out.println(num1-num2);
      case '*' -> System.out.println(num1*num2);
      case '/' -> System.out.println(num1/num2);
      case '%' -> System.out.println(num1%num2);
      default -> System.out.println("eneter a valid operator next time");

    }
  }
}
