package Day8.task1;

import java.util.Scanner;

public class Q33 {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int num=sc.nextInt();
    int sum=0;
    for(int i=1;i<=num;i++){
      sum+=i;
    }
    System.out.println(sum);

  }
  
}
