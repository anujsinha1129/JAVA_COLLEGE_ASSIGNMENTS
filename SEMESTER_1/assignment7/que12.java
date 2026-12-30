import java.util.Scanner;
public class que12 {
    public static void bubbleSort(double[] arr){
        for (int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length-1-i;j++){
                if(arr[j]>arr[j+1]){
                    double temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;                }

            }
        }

    }
    public static void printarray(double arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]+" ");

        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        double arr[]=new double[10];
        System.out.println("enter the value in the array:");
        for (int i=0;i<arr.length;i++){
            arr[i]=sc.nextDouble();

            

        }
        bubbleSort(arr);
        System.out.println("the sorted array");
        printarray(arr);
        sc.close();
        
        
    }
}
