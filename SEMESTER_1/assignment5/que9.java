import java.util.Scanner;
public class que9 {
    public static void main(String[] args) {
        Scanner sc =new Scanner (System.in);
        System.out.print("enter the no. till u want to sum the series");
        int n=sc.nextInt();
        double sum=0;
        while(n>0){
            sum=sum+(1.0*(((Math.pow(-1, n+1))*(2*n/(2*n-1)))));
            n--;
        }
        System.out.println("sum of the series is "+sum);
        sc.close();}
}
