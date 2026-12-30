

import java.util.Scanner;

public class que4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);  
        System.out.println("enter the no. u want to ");     
        int a = sc.nextInt();
        System.out.println("enter the second no u want to check..");
        int b=sc.nextInt();
        int com=0;
        int num=0;

        for (int i=a;i<=b;i++){
            int d=1;
            int s=0;
            while (i>=d){
                if (i%d==0){
                    s=s+1;
                }
                d=d+1;
            }
            if (s>com){
                com=s;
                num=i;
            }
            else if (s==com && i>num){
                num=i;
            }
            // int num=i;


        }
        System.out.println("the no. with highest divisors is "+num+" with "+com);
        sc.close();

         
    }
    
}
