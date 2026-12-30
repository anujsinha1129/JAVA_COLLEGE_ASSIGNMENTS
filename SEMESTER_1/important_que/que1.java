import java.util.Scanner;
public class que1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int random = (int)(Math.random() * 10) + 1;
        int guess=0;

        System.out.println("Guess the number between 1 and 10!");

        do {
            System.out.print("Enter your guess: ");
            guess = sc.nextInt();

            if (guess > random) {
                System.out.println("Too high, try again.");
            } 
            else if (guess < random) {
                System.out.println("Too low, try again.");
            } 
            else {
                System.out.println("Good guess!");
            }

        } while (guess != random);
    }
}
