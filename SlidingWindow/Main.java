public class Main {
    public static void main(String[] args) {

        int[] arr = {1, 2, 11, 1};
        int k = 3;

        int left = 0;
        int sum = 0;
        int maxSum = 0;

        for (int right = 0; right < arr.length; right++) {

            sum += arr[right];

            while (sum > k) {
                sum -= arr[left];
                left++;
            }

            maxSum = Math.max(maxSum, sum);
        }

        System.out.println("Maximum Sum: " + maxSum);
    }
}