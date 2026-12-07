package Day12;

import java.util.Scanner;

public class W3T2 {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the working days:");
    int days=sc.nextInt();
    System.out.println("Enter the Mothly salary:");
    double monthlySalary=sc.nextDouble();
    System.out.println("Enter the attend days");
    int attendedDays=sc.nextInt();
    double salaryPerDay=monthlySalary/days;
    double payAblSalary=attendedDays*salaryPerDay;
    System.out.println("Pay able Salary:"+payAblSalary);

  }
  
}
