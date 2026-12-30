import java.util.*;
public class elec {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the amount of electricity comsumed :");
        int units = sc.nextInt();
        double bill=0.0;
        double dis=0.0;
        if(units<=50){
            bill=units*3;
        }
        else if(units>50 && units<=200){
            bill=(50*3)+(units-50)*4.80;
        }
        else if (units>200 && units<=400){
            bill = (50*3)+150*4.80+(units-200)*5.80;
        }    
        else{
            bill=50*3+150*4.50+200*5.80+(units-400)*6.20;
        }
        double bill_2=bill;
        System.out.println("do you want to pay online ? y/n");
        char ch=sc.next().charAt(0);
        if (ch=='y'){
            dis=bill_2*0.03;
            System.out.println("you have receive 3% off on online payment of rs:"+dis);
            System.out.println("total electric bill is "+ bill_2) ;
            System.out.println("amount payable "+(bill_2-dis));
        }    
        else if(ch=='n'){
            System.out.println("total electric bill is:"+bill);
            System.out.println("amount payable "+bill);

            sc.close();
        }
    }
}        
            
            
        

        

        
        
    
    

