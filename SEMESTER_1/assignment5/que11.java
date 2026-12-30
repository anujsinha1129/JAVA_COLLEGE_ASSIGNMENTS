import java.util.Scanner;
public class que11 {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        System.out.println("enter the no. ");
        int a=sc.nextInt();
        System.out.println("enter the.no. u want to print ");
        int b=sc.nextInt();
        int flag=0;
        for (int i=a;i<=b;i++){
            int n=1;
            int s=0;
            while(n<=i){
                if (i%n==0){
                    s=s+1;
                }
                n=n+1;
            }
            if (flag==0){
                if (s==2){
                System.out.print("the prime no. is "+i);
                flag=1;
            }
            }
            else{
                if (s==2){
                System.out.print(", "+i);
            }
        }
        }
        sc.close();
    }
}
