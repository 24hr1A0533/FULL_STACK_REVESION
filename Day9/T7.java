package Day9;



import java.util.Scanner;

public class T7 {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("enterr the minutes:");
    int minuts=sc.nextInt();
    int hours=minuts/60;
    int remiain=minuts%60;
    System.out.println(hours+" hours and  "  +remiain+" mins");

  }
  
}
