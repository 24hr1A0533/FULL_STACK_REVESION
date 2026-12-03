package Day11;

import java.util.Arrays;

public class Q14 {
  public static void main(String[] args) {
    int arr[]={1,2,4,5};


    for (int i=0;i<arr.length;i++){
      if((i+1) != arr[i]){
        System.out.println("missing :"+(i+1));
        break;
      }
    }
    
  }
  
}
