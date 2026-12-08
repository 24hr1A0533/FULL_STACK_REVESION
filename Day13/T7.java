package Day13;

import java.util.Scanner;

public class T7 {
  public static void main(String[] args) {
      int n=20;
      for(int i=1;i<=n;i++){
        for(int j=1;j<=n;j++){
          if(i != j)
          System.out.println(i+":"+j);
        }
      }

  }
  
}
