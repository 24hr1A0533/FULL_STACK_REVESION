import java.util.Scanner;

public class Q1{
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("enter login hours ");
    int hour=sc.nextInt();
    System.out.println("Enter login mins");
    int mins=sc.nextInt();
    System.out.println("enter logout hour");
    int logouhour=sc.nextInt();
    System.out.println("eneter logout mins");
    int minsout=sc.nextInt();

   int totallogin=hour*60+mins;
   int totallogout=logouhour*60+minsout;

   double totalmins=totallogout-totallogin;
   System.out.println("total time :"+(totalmins/60)+"hours and "+ totalmins%60 +" mins");

    
    
  }
}
