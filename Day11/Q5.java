package Day11;

import java.util.Scanner;

public class Q5 {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int num=sc.nextInt();
    for(int i=1;i<=num;i++){
      if(i%2==0 && i%5==0){
        System.out.println(i);
      }
    }
  }
  
}
