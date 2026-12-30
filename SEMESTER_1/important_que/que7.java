import java.util.Scanner;

public class que7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int original = n;
        int reverse = 0;
        while (n != 0) {
            int digit = n % 10;
            reverse = reverse * 10 + digit;
            n = n / 10;
        }
        int count1 = 0;

        for (int i = 1; i <= original; i++) {
            if (original % i == 0) {
                count1++;
            }
        }
        int count2 = 0;
        for (int i = 1; i <= reverse; i++) {
            if (reverse % i == 0) {
                count2++;
            }
        }
        if (count1 == 2 && count2 == 2) {
            System.out.println(original + " is a twisted prime.");
        } else {
            System.out.println(original + " is not a twisted prime.");
        }
    }
}
