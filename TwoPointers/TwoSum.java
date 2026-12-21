package TwoPointers;

public class TwoSum {
  public static void main(String[] args) {
    int arr[]={1,2,3,4,5,6};
    int i=0;
    int j=arr.length-1;
    int target=7;
    while(i<j){
      if(arr[i]+arr[j]==target){
        System.out.println(arr[i]+" : "+arr[j]);
        i++;
        j--;
      }else if(target>arr[i]+arr[j]){
        i++;
      }else{
        j--;
      }
    }
  }
}
