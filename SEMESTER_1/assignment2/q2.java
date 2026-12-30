import java.util.*;
public class q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println("enter the radius of the circle");
        int radius= sc.nextInt();
        double area = Math.PI *radius *radius;
        System.out.println("The area of the circle with radius " + radius + " is: " + area);
        sc.close();
    }

    
}
