import java.util.Scanner;

public class Q3 { 
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the total Bill:");
    int num1=sc.nextInt();

    System.out.println("Enter the number of people:");
    int num2=sc.nextInt();

    System.out.println("bill for one person:"+(num1/num2));



  }
  
}
