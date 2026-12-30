import java.util.Scanner;

public class grade {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter marks (0-100): ");

		if (!sc.hasNextInt()) {
			System.out.println("Invalid input. Please enter an integer marks value.");
			sc.close();
			return;
		}

		int marks = sc.nextInt();
		if (marks < 0 || marks > 100) {
			System.out.println("Marks should be between 0 and 100.");
		}

		String gradeName;

		// Use switch on the tens place to determine grade
		int key = marks / 10; // 100 -> 10, 95 -> 9, 83 -> 8, etc.
		switch (key) {
			case 10: // fallthrough for 100
			case 9:
				gradeName = "O"; // >=90
				break;
			case 8:
				gradeName = "A"; // 80-89
				break;
			case 7:
				gradeName = "B"; // 70-79
				break;
			case 6:
				gradeName = "C"; // 60-69
				break;
			case 5:
				gradeName = "D"; // 50-59
				break;
			case 4:
				gradeName = "E"; // 40-49
				break;
			default:
				gradeName = "F"; // <40
				break;
		}

		System.out.println("Marks: " + marks + " -> Grade: " + gradeName);
		sc.close();
	}
}
