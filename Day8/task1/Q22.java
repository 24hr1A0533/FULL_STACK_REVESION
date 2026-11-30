package Day8.task1;

import java.util.Scanner;

public class Q22 {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int num=sc.nextInt();
    
    int fact=1;
    while(num>0){
      if(num==0 || num==1){
        System.out.println("factorial is 1");
      }
      fact *=num;
      num--;
    }
    System.out.println("factorial:"+fact);
  }
  
}
