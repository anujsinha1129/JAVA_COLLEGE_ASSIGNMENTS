import java.util.Scanner;

public class bule {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int n = sc.nextInt();
        boolean a=(n%5==0);
        boolean b=(n%6==0);
        System.out.println("is"+n+"divisible by 5 and 6"+(a||b));
        sc.close();
    }
    
}
