// import java.util.Scanner;
public class que2 {
    public static int countdigits(int n){
        int count=0;
        while(n>0){
        n=n/10;
        count ++;
    }
    return count;    
    }
    public static int power(int a,int b){
        int result=1;
        for (int i=1;i<=b;i++){
            result=result*a;

        }
        return result;

    }
    public static boolean isarmstrong(int n){
        int count=countdigits(n);
        int temp=n;
        int s=0;
        while(temp>0){
            int rem=temp%10;
            s=s+power(rem, count);
            temp=temp/10;
        }
        return s==n;
    }
    

    public static void main(String[] args) {
        int count=0;
        // Scanner sc=new Scanner (System.in);
        for(int i=100;i<=10000;i++){
            if(isarmstrong(i)){
                System.out.println(i);
                count++;
            }

        }
        System.out.println("the total no. of armstrong is "+ count);
        


        
    }
}
