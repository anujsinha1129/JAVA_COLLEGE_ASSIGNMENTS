import java.util.Scanner;
public class que14 {
    public static String decimalToOctal(int decimal){
        int s=0;
        String octal="";
        int n=decimal;
        
        while (n>0) {
            s=n%8;
            octal=s+octal;
            n=n/8;


        }
        return octal;

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        System.out.println("enter the decimal no. that which u want to convert into octal:");
        int n=sc.nextInt();
        // decimalToOctal(n);
        // sc.close();
        String s=decimalToOctal(n);
        System.out.println("the converse is :"+ s);
        sc.close();


        
    }
}
