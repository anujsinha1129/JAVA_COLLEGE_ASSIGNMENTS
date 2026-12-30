import java.util.Scanner;

public class que6 {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an integer number: ");
        int num = sc.nextInt();
        // int original = num; 
        int newNumber = 0;
        int placeValue = 1;   // keeps track of digit position for the new number
        while (num != 0) {
            int digit = num % 10;   // extract last digit
            if (digit != 0) {
                newNumber = digit * placeValue + newNumber;
                placeValue *= 10;
            }
            num = num / 10;          // remove last digit
        }
        System.out.println("The new number is " + newNumber);
    }
}
