import java.util.Scanner;

public class que5a {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the 2 numbers to find GCD");
        int a = sc.nextInt();
        int b = sc.nextInt();

        int r;

        // Euclid's Algorithm
        while (b != 0) {
            r = a % b;
            a = b;
            b = r;
        }

        System.out.println("The GCD is " + a);
        sc.close();
    }
}
