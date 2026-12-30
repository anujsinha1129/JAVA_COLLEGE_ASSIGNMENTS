import java.util.Scanner;

public class reattempt3 {
    public static void main(String[] args) {
        Scanner sc =new Scanner (System.in);
        System.out.println("enter the no. u want to check the strong no.;");
        int a = sc.nextInt();
        int d=a;
        int sum=0;
        while (a>0){
            int r=a%10;
            int s=1;
            for (int i=1;i<=r;i++){
                s=s*i;
            }
            sum=sum+s;
            a=a/10;
            // System.out.println(sum);
        }
        if (sum==d){
            System.out.println(d+" is a strong no.");

        }
        else{
            System.out.println(d+" is not a strong no.");
        }
        sc.close();
    }
    
}
