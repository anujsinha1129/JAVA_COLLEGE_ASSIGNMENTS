import java.util.Scanner;

public class asi4q14 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the value of n:");
        int n=sc.nextInt();
        int a=0;
        int b=1;
        while(n>0){
            if(n%2==0){
                a=a+n;
            }
            else{
                b=b*n;
                

            }
            n=n-1;
            
        }
        System.out.println("the sum of even no."+a);
        System.out.println("the product of odd no."+b);
        sc.close();
    }
    
}
