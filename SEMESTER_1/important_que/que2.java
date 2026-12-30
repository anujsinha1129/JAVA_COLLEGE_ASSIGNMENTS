import java.util.Scanner;
public class que2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num=0;
        do {
            System.out.print("Enter a number (0 to stop): ");
            num = sc.nextInt();

            if (num == 0) {
                System.out.println("Program terminated.");
            }
            else if (num % 2 == 0) {
                System.out.println(num + " is an even number.");
            }
            else {
                System.out.println(num + " is an odd number.");
            }
        } while (num != 0);
    }
}
