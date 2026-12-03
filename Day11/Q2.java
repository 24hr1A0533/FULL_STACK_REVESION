package Day11;

public class Q2 {
  public static void main(String[] args) {
    int[] arr={2,3,4,5,6,7};
    int temp=arr[0];
    for (int i=0;i<arr.length;i++){
      if(i==arr.length-1){
        arr[i]=temp;
      }else{
        arr[i]=arr[i+1];
      }
    }
    for(int k:arr){
      System.out.println(k);
    }
  }
  
}
