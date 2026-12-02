import java.util.Scanner;
public class Q2 {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the distance:");
    int distance=sc.nextInt();
    System.out.println("ENter the mileage:");
    int mileage=sc.nextInt();
    System.out.println("enter the fuel price:");
    int cost=sc.nextInt();
    double totalfuelinleter=distance/mileage;
    System.out.println("total cost:"+totalfuelinleter*cost);
  }
  
}
