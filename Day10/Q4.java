import java.util.Scanner;

public class Q4 {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the days:");
    int num1=sc.nextInt()*86400;
    System.out.println("Enter hours:");
    int num2=sc.nextInt()*3600;
    System.out.println("Enter the number of minuts:");
    int num3=sc.nextInt()*60;

    System.out.println("total number of Seconds:"+(num1+num2+num3));
  }
  
}
