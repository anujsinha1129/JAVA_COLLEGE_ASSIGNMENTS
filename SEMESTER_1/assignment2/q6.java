import java.util.*;
public class q6 {
    public static void main(String[] args) {
        Scanner sc =new Scanner (System.in);
        System.out.println("enter the base :");
        int base = sc.nextInt();
        System.out.println("enter the power");
        int power = sc.nextInt();
        int result =Math.powExact(base, power);
        System.out.println("a="+base +" "+"b="+power+" "+"result="+result);
        sc.close();
    }
}
