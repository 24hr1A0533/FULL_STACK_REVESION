package Day11;

public class Q6 {
  public static void main(String[] args) {
    int[]arr={1,2,3,4,5,6,7,8,9,10};
    int sum=0;
    for(int i=2;i<arr.length;i+=2){
      sum +=arr[i];
    }
    System.out.println("sum"+sum);
  }
  
}
