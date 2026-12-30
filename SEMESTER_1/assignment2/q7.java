import java.util.*;
public class q7 {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("enter the number:");
        int n = sc.nextInt();
        System.out.println("The sum of digits is:");
        System.out.println((n%10)+(n/10)%10+(n/100)%10);
        sc.close();
        
    }

    
}
