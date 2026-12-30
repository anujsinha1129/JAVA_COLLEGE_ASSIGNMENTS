import java.util.Scanner;
public class que6 {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        System.out.println("enter the no." );
        int n=sc.nextInt();
        double sum=0;
        for (int i=1;i<=n;i++){
            sum = sum +(1.0/(i*i));


        }
        System.out.println("the sum of the series is "+sum);
        sc.close();
    }
    
}
