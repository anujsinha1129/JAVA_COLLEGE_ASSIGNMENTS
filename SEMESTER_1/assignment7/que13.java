import java.util.Scanner;
public class que13 {
    public static void fillarray(int arr[]){
        for(int i=0;i<arr.length;i++){
            arr[i]=(int)(Math.random()*100+50);

        }



    }
    public static void printArray(int[] arr){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public static void reverseArray(int[] arr){
        for(int i=arr.length-1;i>=0;i--){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        int arr[]=new int [10];
        fillarray(arr);
        System.out.println("the array is :");
        printArray(arr);
        System.out.println("the reversed array is :");
        reverseArray(arr);
        sc.close();


        
    }
}
