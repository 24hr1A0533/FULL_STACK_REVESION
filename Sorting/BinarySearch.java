package Sorting;

public class BinarySearch {
  public static void main(String[] args) {
    int arr[]={1,2,3,4,5,6,7,8};
    int high=arr.length-1;
    int low=0;
    int target=1;
    while(low<=high){
      int mid=low+(high-low)/2;
      if(arr[mid]==target){
        System.out.println("target found ");
        break;
      }else if(target>arr[mid]){
        low=mid+1;
      }else{
        high=mid-1;
      }
    }
  }
  
}
