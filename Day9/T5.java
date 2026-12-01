package Day9;

import java.util.Scanner;

public class T5 {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("ennter basic salary:");
    double bsaeSalary=sc.nextDouble();
    System.out.println("enetr HRA0:");
    double hra=sc.nextDouble();
    System.out.println("enetr the Da :");
    double da=sc.nextDouble();
    System.out.println("gross salary:"+(bsaeSalary+hra+da));

  }
  
}
