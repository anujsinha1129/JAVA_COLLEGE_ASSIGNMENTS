import java.util.Scanner;

public class asi4q3{
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int a;
        do{
            System.out.println("enter a no.(0 to stop)");
            a=sc.nextInt();
            if (a==0){
                System.out.println("program terminated");

            }
            else if (a%2==0){
                System.out.println(a+"is a even number");
            }
            else{
                System.out.println(a+"is a odd number");
            }
        }while(a !=0);
        sc.close();
        
        

    }


}