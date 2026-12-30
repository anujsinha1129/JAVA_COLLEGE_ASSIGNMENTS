import java.util.Scanner;
public class que8b {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        System.out.println("enter the no. till u want to print the pattern");
        int n=sc.nextInt();
        for (int i=n;i>=1;i--){
            for (int j=1;j<=i-1;j++){
                System.out.print(" ");
            }
            for (int k=1;k<=n-i+1;k++){
                System.out.print("*");
            }
            System.out.println();
        }
        sc.close();


    }
}
