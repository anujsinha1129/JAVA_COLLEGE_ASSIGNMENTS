import java.util.Scanner;

public class palimdrom {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println("enter the digit u want to check palindrom");
        int a=sc.nextInt();
        int c=a;
        int b=0;
        int s=0;
        do{ 
            b=a%10;
            s=(s*10)+b;
            

            a=a/10;



            
        }while(a>0);
        if(s==c){
            System.out.println("palimdrom");

        }
        else{
            System.out.println("not palimdron");
        }
        sc.close();
    }
    
}
