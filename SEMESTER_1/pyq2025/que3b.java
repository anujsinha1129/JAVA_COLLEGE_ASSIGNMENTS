import java.util.Scanner;
public class que3b {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        System.out.println("enter the saving of the john ");
        int x=sc.nextInt();
        System.out.println("enter the saving of the mike ");
        int y=sc.nextInt();
        if (x>y){
            System.out.println("john will buy the ticket first ");
        }
        else{
            System.out.println("mick will buy the ticket first ");
        }

sc.close();
    }
    
}
