import java.util.*;
public class q5 {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        System.out.print("Enter the x1 and y1");
        float x1=sc.nextFloat();
        float y1=sc.nextFloat();
        System.out.println("Enter the x2 and y2");
        float x2=sc.nextFloat();
        float y2=sc.nextFloat();
        float distance=(float) Math.sqrt(Math.pow(x2-x1, 2) + Math.pow(y2-y1, 2));
        System.out.println("the distance bet them is "+distance);
        sc.close();
        

    }
    
}
