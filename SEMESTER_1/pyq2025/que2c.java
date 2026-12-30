// package pyq2025;
import java.util.Scanner;
public class que2c {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        System.out.println("enter the radius of the cylender ");
        double a=sc.nextDouble();
        System.out.println("enter the height of the cylender ");
        double h=sc.nextDouble();
        double c=0;
        c=(Math.PI)*a*a+2*(Math.PI)*a*h;
        System.out.println("the area is "+c);

sc.close();
    }
}
