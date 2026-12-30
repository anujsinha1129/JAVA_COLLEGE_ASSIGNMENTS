import java.util.Scanner;

public class que8b {
    public static int reverse (int n){
        int c=0;
        int reverse=0;
        while(n>0){
            reverse=n%10;
            c=c*10+reverse;
            n=n/10;

        }
        return c;    
                    
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the no.");
        int number =sc.nextInt();
        int s=reverse(number);
        
        System.out.println("the reverse of the no. "+s);

        

}
}
