import java.util.Scanner;

public class que9b {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter value of m:");
        int m = sc.nextInt();

        System.out.println("Enter value of n:");
        int n = sc.nextInt();

        // factorial of all numbers between m and n
        for (int i = m; i <= n; i++) {

            int fact = 1;

            for (int j = 1; j <= i; j++) {
                fact = fact * j;
            }

            System.out.println("Factorial of " + i + " = " + fact);
        }

        sc.close();
    }
}
