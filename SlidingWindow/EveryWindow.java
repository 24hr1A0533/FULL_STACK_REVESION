public class EveryWindow {
    public static void main(String[] args) {
        int[] arr = {5, 2, -3, 4, -6};
        int k = 2;

        for (int i = 0; i <= arr.length - k; i++) {
          boolean found=false;
            for (int j = i; j < i + k; j++) {
                if(arr[j]<0){
                  System.out.println(arr[j]);
                  break;
                }
            }
            System.out.println();
        }
    }
}