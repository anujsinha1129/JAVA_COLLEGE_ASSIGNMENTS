import java.util.Scanner;
public class que5 {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        System.out.println("enter the no. till u want to sum the series:" );
        int n=sc.nextInt();
        int sum=0;
        for (int i=1;i<=n;i++){
            int inersum=0; // isko yaha likhna parega kyuki har baar inner loop ke liye reset karna hai
            for (int j=1;j<=i;j++){
                inersum=inersum+j;
             }
             sum=sum+inersum;
            }
        System.out.println("the sum of the series is "+sum);
        sc.close();
                     
    

    }
}