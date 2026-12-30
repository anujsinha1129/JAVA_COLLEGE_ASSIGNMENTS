import java.util.Scanner;
public class que8a {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        System.out.println("enter the no. till u want to pront the pattern");
        int n=sc.nextInt();
        for (int i=1;i<=n;i++){
            for (int j=1;j<=i;j++){
                System.out.print("$");
            }
            System.out.println();
        }
        sc.close();

    }
    
}
