// package assignment5;

import java.util.*;
public class que1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a no. u want to check twisted pair or not: ");
        int a=sc.nextInt();
        int s=a;
        int r=0;
        int d1=0;
        int d2=0;
        while (a>0){
            r=(r*10)+(a%10);
            a=a/10;
        }
        for (int i = 2;i<s;i++){
            if (s%i==0){
                d1=d1+1;
            }
        }
        for (int j=2;j<r;j++){
             if (r%j==0){
                d2=d2+1;
            }
        }
        if (d1 == 0 && d2 == 0 && s > 1 && r > 1){
            System.out.println("twiseted pair ");
        }
        else{
            System.out.println("not twisted pair");
        }
        sc.close();
    }

    
}
