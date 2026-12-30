// package assignment5;
import java.util.*;

public class que2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        System.out.println("enter the first no.: ");
        int a=sc.nextInt();
        int s=0;
        System.out.println("enter the second no.: ");
        int b=sc.nextInt();
        int c=0;
        for (int i=1;i<=a/2;i++){
            if (a%i==0){
                s=s+i;
            }    
        }
        for (int j=1;j<=b/2;j++){
            if (b%j==0){
                c=c+j;
            }
        }
        if (s==b && c==a){
            System.out.println( "this is a amicable no.");
        }
        else{
            System.out.println("this is not a amicable no.");
        }
        sc.close();


    }
    
}
