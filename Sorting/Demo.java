package Sorting;

public class Demo {
  public static void main(String[] args) {
    int arr[]={3,4,24,56,32,4};
    for(int i=1;i<arr.length;i++){
      int j=i-1;
      int key=arr[i];

      while(j>=0&&key<arr[j]){
        arr[j+1]=arr[j];
        j--;
      }
      arr[j+1]=key;

    }
    for(int k:arr){
      System.out.println(k);
    }
  }
  
}
