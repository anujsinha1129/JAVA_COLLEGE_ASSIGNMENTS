import java.util.Scanner;
public class que7d {
    public static void main(String[] args) {
        Scanner sc =new Scanner (System.in);
        System.out.print("enter the no. tilll u want to make the pattern:");
        int n=sc.nextInt();
        for(int i=0;i<n;i++){
            for (int j=65;j<=65+i;j++){
                System.out.print((char)(j));

            }
            System.out.println();
        }
        sc.close();

    }
    
}
