import java.util.Scanner;
public class que12 {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        System.out.println("enter the no. from where u want the factorial ");
        int a=sc.nextInt();
        System.out.println("enter the no. upto where u want the factorial ");
        int b=sc.nextInt();
        for (int i=a;i<=b;i++){
            int fact=1;
            int n=i;

            while(n>=1){
                fact=fact*n;
                n--;
            }
            System.out.println("the factorial of "+i+" is :"+fact);

        }
        sc.close();

    }
}
