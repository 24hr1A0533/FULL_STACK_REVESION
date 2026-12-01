package Day9;

import java.util.Scanner;

public class T11 {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int age=sc.nextInt();
    if(age>18){
      System.out.println("eligible for driving license");
    }else{
      System.out.println("not eligiblw for driving license");
    }
  }
  
}
