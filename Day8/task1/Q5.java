package Day8.task1;

import java.util.Scanner;

public class Q5 {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int num =sc.nextInt();
    int pre=num;
    int temp;
    int rev=0;

    while(num>0){
      temp=num%10;
      rev=rev*10+temp;
      num=num/10;

    }
    if(pre==rev)System.out.println("palindrome");
    else System.out.println("not a palindrome");

  }
  
}
