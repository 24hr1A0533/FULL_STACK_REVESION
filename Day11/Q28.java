package Day11;

import java.util.Arrays;

public class Q28 {
  public static void main(String[] args) {
    int []arr={2,3,4,0,0,9382,873,3,4543,3};
    int index=0;
    for(int i=0;i<arr.length;i++){
      if(arr[i]!=0){
        arr[index]=arr[i];
        index++;

      }
    }
    while(index <arr.length){
      arr[index]=0;
      index++;

    }
    System.out.println(Arrays.toString(arr));
    
  }
  
}
