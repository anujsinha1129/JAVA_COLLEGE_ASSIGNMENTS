import java.util.*;;

public class niven {
    public static void main(String[] args) {
        Scanner sc =new Scanner (System.in);
        System.out.println("enter the digit u want to check");
        int a=sc.nextInt();
        int b=0;
        int c=a;
        int n=0;
        while(a>0){
            b=a%10;
            n=n+b;
            a=a/10;

        }
        if(c%n==0){
            System.out.println("it is niven no.");

        }
        else{
            System.out.println("not niven no.");
        }
        sc.close();
    }
}