import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;

public class q15 {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);

		System.out.println("Enter your choice: 0=scissor, 1=rock, 2=paper");
		if (!in.hasNextInt()) {
			System.out.println("Invalid input. Please enter 0, 1 or 2.");
			in.close();
			return;
		}

		int user = in.nextInt();
		if (user < 0 || user > 2) {
			System.out.println("Choice must be 0, 1 or 2.");
			in.close();
			return;
		}

		int comp = ThreadLocalRandom.current().nextInt(0, 3);

		String[] names = {"Scissor", "Rock", "Paper"};
		System.out.println("You: " + names[user] + "  Computer: " + names[comp]);

		// Decide winner with simple if/else ladder
		if (user == comp) {
			System.out.println("Result: It's a draw.");
		} else if (user == 0 && comp == 2) {
			System.out.println("Result: You win! Scissor cuts Paper.");
		} else if (user == 1 && comp == 0) {
			System.out.println("Result: You win! Rock breaks Scissor.");
		} else if (user == 2 && comp == 1) {
			System.out.println("Result: You win! Paper covers Rock.");
		} else {
			System.out.println("Result: Computer wins.");
		}

		in.close();
	}

	// // private static String choiceToString(int c) {
	// 	if (c == 0) return "Scissor";
	// 	else if (c == 1) return "Rock";
	// 	else if (c == 2) return "Paper";
	// 	else return "Unknown";
	
}
