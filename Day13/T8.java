package Day13;

public class T8 {
  public static void main(String[] args) {
     int[] arr={1,2,3,4,5,6,7,8,1,2,3};
     int cou=0;
     for(int i=0;i<arr.length;i++){
      for(int j=i+1;j<arr.length;j++){
        if(arr[i]==arr[j]){
          cou++;
        }
      }
     }
     System.out.println(cou);
  }
  
}
