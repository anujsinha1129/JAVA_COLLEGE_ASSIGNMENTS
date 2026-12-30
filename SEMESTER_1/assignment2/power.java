import java.util.Scanner;

public class power {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        System.out.println("enter the base and power");
        int base=sc.nextInt();
        int power=sc.nextInt();
        int c=1;

        for(int i=1;i<=power;i++){
            c=c*base;
        }
        System.out.println(c);
        sc.close();
    }

    
}
