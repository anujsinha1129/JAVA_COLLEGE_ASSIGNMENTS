import java.util.*;
public class asi4q7 {

    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        System.out.println("which table u want to print");
        int a=sc.nextInt();
        int i;
        for(i=1;i<=3;i++){
            System.out.println(a+"*"+i+"="+a*i);
        }
        
        while(i<=6){
            System.out.println(a+"*"+i+"="+a*i);
            i=i+1;
        }
        do{
            System.out.println(a+"*"+i+"="+a*i);
            i=i+1;
        }while(i<=10);
        sc.close();
        
}
}