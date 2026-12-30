import java.util.Scanner;
public class que8d {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        System.out.print("enter the no. till u want to print the pattern");
        int a=sc.nextInt();
        for(int i=1;i<=a;i++){
            for (int j=1;j<i;j++){
                System.out.print(" ");
            }
            for(int k=1;k<=a-i+1;k++){
                System.out.print("$");
            }
            System.out.println();
        }sc.close();
    }
}
