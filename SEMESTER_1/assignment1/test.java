import java.util.concurrent.ThreadLocalRandom;

public class test {
	public static void main(String[] args) {
		// Generate a random integer between 1 and 12 (inclusive)
		int monthNum = ThreadLocalRandom.current().nextInt(1, 13);

		String month;
		if (monthNum == 1) {
			month = "January";
		} else if (monthNum == 2) {
			month = "February";
		} else if (monthNum == 3) {
			month = "March";
		} else if (monthNum == 4) {
			month = "April";
		} else if (monthNum == 5) {
			month = "May";
		} else if (monthNum == 6) {
			month = "June";
		} else if (monthNum == 7) {
			month = "July";
		} else if (monthNum == 8) {
			month = "August";
		} else if (monthNum == 9) {
			month = "September";
		} else if (monthNum == 10) {
			month = "October";
		} else if (monthNum == 11) {
			month = "November";
		} else if (monthNum == 12) {
			month = "December";
		} else {
			// This branch should never happen because monthNum is 1..12
			month = "Unknown";
		}

		System.out.println("Generated number: " + monthNum);
		System.out.println("Month: " + month);
	}
}
