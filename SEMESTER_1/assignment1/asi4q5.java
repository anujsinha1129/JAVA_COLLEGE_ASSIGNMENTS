import java.util.Scanner;

public class asi4q5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int start = sc.nextInt();

        System.out.print("Enter second number: ");
        int end = sc.nextInt();

        System.out.print("Enter increment value: ");
        int increment = sc.nextInt();

        int sum = 0;
        System.out.println("Numbers from " + start + " to " + end + " (increment by " + increment + "):");

        for (int i = start; i <= end; i =i+ increment) {
            System.out.println(i);
            sum =sum+ i;
        }

        System.out.println("\nSum of all numbers: " + sum);

        sc.close();
    }
}
