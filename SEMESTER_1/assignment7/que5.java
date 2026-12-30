import java.util.Scanner;
public class que5 {
    public static int secondlargest(int arr[]){
        int secondlargest=0;
        int largets=arr[0];
        for (int i=0;i<arr.length;i++){
            if (arr[i]>largets){
                secondlargest=largets;
                largets=arr[i];
    
            }
        }
        return secondlargest;

}

    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        System.out.println("enter the size of the array");
        int n=sc.nextInt();
        int arr[]=new int[n];
        System.out.println("enter the element os the array");
        for (int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();

        }
        int a=secondlargest(arr);
        System.out.println("the second largest element in the array is "+a);
        sc.close();

    }
}
