import java.util.Scanner;
public class que9a {
    public static void delete(int[] A, int ele) {

    int index = -1;

    // element search
    for (int i = 0; i < A.length; i++) {
        if (A[i] == ele) {
            index = i;
            break;
        }
    }

    // if element not found
    if (index == -1) {
        System.out.println("Element is not present");
        return;
    }

    // delete element (shift elements)
    for (int i = index; i < A.length - 1; i++) {
        A[i] = A[i + 1];
    }

    // display array after deletion
    System.out.println("Array after deletion:");
    for (int i = 0; i < A.length - 1; i++) {
        System.out.print(A[i] + " ");
    }
}
public static void main(String[] args) {
    Scanner sc=new Scanner (System.in);
    System.out.println("enter the length of array");
    int n=sc.nextInt();
    int arr[]=new int[n];
    for (int i=0;i<arr.length;i++){
        arr[i]=sc.nextInt();

    }
    System.out.println("entr the no. u want to delete");
    int d=sc.nextInt();
    delete(arr, d);
    

}

}
