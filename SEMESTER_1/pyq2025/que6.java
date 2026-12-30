import java.util.Scanner;
public class que6 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the no. till u want to sum");
        int c=sc.nextInt();
        int totalsum=0;
        for (int i=1;i<=c;i++){
            int s=0;
            for(int j=1;j<=i;j++){
                s=s+j;
            }
            totalsum=totalsum+s;

        }
        sc.close();
        System.out.println("the total "+totalsum);
    }
}
