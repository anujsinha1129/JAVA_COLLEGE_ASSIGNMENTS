import java.util.Scanner;

// import javax.swing.plaf.TreeUI;

// import java.util.Scanner;

public class que8 {
    public static void fillarray(int arr[]){
        for (int i=0;i<arr.length;i++){
            arr[i]=(int)(Math.random() * 29) + 2;


        }
    }
    public static void printarray(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public static boolean isPrime(int num){
        int s=num;
        // int y=0;
        if (num<=1)
        return false;


        for (int i=2;i<num;i++){
            if (s%i==0)
                return false;
        }  
        return true;    
    }
    public static int countprime(int arr[]){
        int count=0;
        for(int i=0;i<arr.length;i++){
            if (isPrime(arr[i])){
                count=count+1;
            }
        }
        return count;
    }
    
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int arr[]=new int[10];
        fillarray(arr);
        System.out.println("the array");
        printarray(arr);
        // System.out.println("enter the no. to check whether it is prime or not ");
        // int n=sc.nextInt();
        // isPrime(n);
        int f=countprime(arr);
        System.out.println("the total prime is "+ f);

        sc.close();


        
    }
}
