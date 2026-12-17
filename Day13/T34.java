package Day13;

public class T34 {
    public static void main(String[] args) {
        int n = 20;
        int power = 1;

        while (power * 2 <= n) {
            power = power * 2;
        }

        System.out.println("Largest power of 2 <= " + n + " is " + power);
    }
}
