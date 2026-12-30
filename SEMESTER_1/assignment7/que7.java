import java.util.Scanner;
public class que7 {
    public static void readarray(int arr[],Scanner sc){
        System.out.println("enter the element of the array:");
        for (int i=0;i<10;i++){
            arr[i]=sc.nextInt();
        }
        
        
    }
    public static void rotateClockwise(int[] arr){
    int last=arr[arr.length-1] ;
    for (int i=arr.length-1;i>0;i--){
    arr[i]=arr[i-1];
    // for (int i=0;i<arr.length;i++){
    //     arr[i+1]=arr[i];
    
    
    }
    arr[0]=last;

    }
    public static void printarray(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");

        }
        System.out.println();
    }



    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        int arr[]=new int[10];
        readarray(arr,sc);
        System.out.println("the array before rotation ");
        printarray(arr);
        rotateClockwise(arr);
        System.out.println("the array after. rotation ");
        printarray(arr);

        sc.close();

        
    }
    
}
