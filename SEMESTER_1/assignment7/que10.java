import java.util.Scanner;

public class que10 {

    // Method to eliminate duplicates
    public static int[] eliminateDuplicates(int[] arr) {
        int[] temp = new int[arr.length];
        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            boolean isDuplicate = false;

            // check if list[i] already exists in temp
            for (int j = 0; j < count; j++) {
                if (arr[i] == temp[j]) {
                    isDuplicate = true;
                    break;
                }
            }

            // if not duplicate, add to temp
            if (!isDuplicate) {
                temp[count] = arr[i];
                count++;
            }
        }

        // create array of exact size
        int[] result = new int[count];
        for (int i = 0; i < count; i++) {
            result[i] = temp[i];
        }

        return result;
    }

    // Main method
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = new int[10];

        System.out.print("Enter ten numbers: ");
        for (int i = 0; i < 10; i++) {
            arr[i] = sc.nextInt();
        }

        int[] distinct = eliminateDuplicates(arr);

        System.out.print("The distinct numbers are: ");
        for (int i = 0; i < distinct.length; i++) {
            System.out.print(distinct[i] + " ");
        }

        sc.close();
    }
}
