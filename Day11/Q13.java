package Day11;

import java.util.Scanner;

public class Q13 {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enetr ATM pin :");
    int pin=1234;
   
    for(int i=1;i<=3;i++){
    
     int num=sc.nextInt();

     if(pin==num){
      System.out.println("Access Granted");
      break;
     }else{
      System.out.println("Try again");
     }
       if(i==3){
        System.out.println("Account temperveroly blocked");
        System.exit(1);
      }
    }


  }
}
