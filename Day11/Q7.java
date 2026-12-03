package Day11;

import java.util.Scanner;

public class Q7 {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int workedHours=sc.nextInt();
    int ExtraHours=workedHours-40;
    
    System.out.println("weekly salary:"+((40*200)+(300*ExtraHours)));
  }
  
}
