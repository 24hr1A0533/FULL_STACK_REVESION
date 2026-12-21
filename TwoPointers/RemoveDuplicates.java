package TwoPointers;

public class RemoveDuplicates {
  public static void main(String[] args) {
    
  
  int arr[]={1,1,2,2,3,4,4};
  int size=arr.length;
  int count=0;
 
  for(int i=0;i<size-1;i++){
    if(arr[i]==arr[i+1]){
      count++;
    }
  }
  System.out.println(count);
}


}
