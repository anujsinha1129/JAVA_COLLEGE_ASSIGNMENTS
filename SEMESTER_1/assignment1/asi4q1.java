import java.util.*;
public class asi4q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println("enter the number u want to check");
        int a=sc.nextInt();
        int s=0;
        int r=0;
        while (a>0){
            r=a%10;
            s=s+r;
            a=a/10;

        }
        if(s%9==0){
            System.out.println( "no. is divisible by 9");

        }
        else{
            System.out.println("no. is not divisible by 9");
        }




        sc.close();
        
    }
    
}
