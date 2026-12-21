package TwoPointers;

public class ReverseArray {
  public static void main(String[] args) {
    int arr[]={10,20,30,40,50};
    int temp=0;
    int high=arr.length-1;
    int low=0;
    while(low<high){
      temp=arr[low];
      arr[low]=arr[high];
      arr[high]=temp;
      low++;
      high--;
    }
    for(int k:arr){
      System.out.print(k+" ");
    }

  }
}
