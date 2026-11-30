package Day8.task1;

import java.util.Scanner;

public class Q24 {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int num=sc.nextInt();
    int temp=0;
    int rev=0;
    while(num>0){
     temp=num%10;
     rev =rev*10+temp;
     num=num/10;
    }
    System.out.println(rev);
  }
}
