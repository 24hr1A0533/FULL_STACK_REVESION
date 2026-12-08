package Day13;

public class T30 {
  public static void main(String[] args) {
   
      int arr[] = {1, 2, 3, 2, 4, 1, 5};

      for(int i=0;i<arr.length;i++){
        for(int j=1+i;j<arr.length;j++){
          if(arr[i]==arr[j]){
            System.out.println(arr[i]);
          }
        }
      }
  }
  
}
