import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of units consumed: ");
        int units = sc.nextInt();

        double bill;

        if (units <= 50) {
            bill = units * 3.00;
        }
        else if (units <= 200) {
            bill = (50 * 3.00) + ((units - 50) * 4.80);
        }
        else if (units <= 400) {
            bill = (50 * 3.00)
                 + (150 * 4.80)
                 + ((units - 200) * 5.80);
        }
        else {
            bill = (50 * 3.00)
                 + (150 * 4.80)
                 + (200 * 5.80)
                 + ((units - 400) * 6.20);
        }

        System.out.print("Do you want to pay your bill online? (Y/N): ");
        char choice = sc.next().charAt(0);

        if (choice == 'Y' || choice == 'y') {
            bill = bill - (bill * 0.03);
            System.out.println("3% discount applied.");
        }

        System.out.println("Total bill = Rs. " + bill);
    }
}
