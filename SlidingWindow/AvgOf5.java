package SlidingWindow;

public class AvgOf5 {
  public static void main(String[] args) {
    int arr[]={1,3,2,6,-1,4,1,8,2};
    int k=5;
    double sum=0;
    double avg=0;
    for(int i=0;i<k;i++){
      sum+=arr[i];
    }
    avg=sum/k;
    System.out.println(avg);

    for(int i=k;i<arr.length;i++){
      sum=sum-arr[i-k];
      sum=sum+arr[i];
      System.out.println(sum/k);
    }
  }
  
}
