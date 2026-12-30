import java.util.Scanner;

public class que15 {

    // Method to move zeros to beginning
    public static int[] moveZeros(int arr[]) {
        int[] result = new int[arr.length];
        int index = 0;

        // Count zeros
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 0) {
                index++;
            }
        }

        // Place non-zero elements after zeros
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                result[index] = arr[i];
                index++;
            }
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[10];
        System.out.println("Enter 10 integers:");
        for (int i = 0; i < 10; i++) {
            arr[i] = sc.nextInt();
        }
        int[] ans = moveZeros(arr);

        System.out.println("Array after moving zeros to beginning:");
        for (int i = 0; i < ans.length; i++) {
            System.out.print(ans[i] + " ");
        }

        sc.close();
    }
}
