import java.util.*;

public class q3 {
    public static void main(String[] args) {
        Scanner sc= new Scanner (System.in);
        System.out.println("enter the baisc salary :");
        float basic=sc.nextFloat();
        
        double da=basic*0.4;
        double hra=basic*0.2;
        double gs=basic+da+hra;
        System.out.println("DA is :"+da);
        System.out.println("HRA is :"+hra);
        System.out.println("The gloss salary is :"+ gs);
        sc.close();


        
    }
    
}
