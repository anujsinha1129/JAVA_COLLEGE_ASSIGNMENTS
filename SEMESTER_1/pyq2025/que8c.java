import java.util.Scanner;
public class que8c {
    public static int getpentagonal(int n){
        int s=n*(3*n-1)/2;
        return s;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter the no. till u want the series");
        int j=sc.nextInt();
        for (int i=1;i<=j;i++){
            int o=getpentagonal(i);
            System.out.println(o);


        }
        sc.close();
        

    }
}
