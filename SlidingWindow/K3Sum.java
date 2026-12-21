package SlidingWindow;

public class K3Sum {
  public static void main(String[] args) {
    int arr[]={2,4,6,8,10,12};
    int k=3;

    int sum=0;
    for(int i=0;i<k;i++){
      sum +=arr[i];
    }
    int maxSum=sum;
    
    for(int i=k;i<arr.length;i++){
      sum=sum-arr[i-k];
      sum=sum+arr[i];
      maxSum=Math.max(maxSum, sum);
    }
    System.out.println("max sum :"+maxSum);

  }
  
}
