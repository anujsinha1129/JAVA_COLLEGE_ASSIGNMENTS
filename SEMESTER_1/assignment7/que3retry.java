import java.util.Scanner;
public class que3retry {
    public static void readarray(int[] arr,Scanner sc){
        // Scanner sc =new Scanner (System.in);
        System.out.println("enter the elements of array");
        for (int i =0;i<10;i++){
            arr[i]=sc.nextInt();
        }
    }
    public static int countoccurence(int[] arr,int n){
        int count =0;
        for (int i=0;i<10;i++){
            if (arr[i]==n){
                count++;
            }

        }
        return count;   

    }
    public static void main(String[] args) {
        Scanner sc =new Scanner (System.in);
        int n=10;
        int[] arr=new int[n];
        readarray(arr,sc);
        System.out.println("enter the no. u want to search");
        int a=sc.nextInt();
        int c =countoccurence(arr,a);
        System.out.println("the no. of " +a + " occurence is "+c);
        sc.close(); 


    }
}
