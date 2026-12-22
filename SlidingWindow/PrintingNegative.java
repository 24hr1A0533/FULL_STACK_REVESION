import java.util.LinkedList;
import java.util.Queue;

public class PrintingNegative {
  public static void main(String[] args) {
    int arr[]={1,-2,3,-4,5};
    Queue<Integer> qe=new LinkedList<>();
    for(int i=0;i<arr.length;i++){
      if(arr[i]<0){
        qe.add(i);
      }
    }
    System.out.println(qe);
  }
  
}
