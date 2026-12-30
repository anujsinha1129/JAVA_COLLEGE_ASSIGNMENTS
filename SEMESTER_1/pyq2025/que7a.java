import java.util.Scanner;
public class que7a {
    public static int count(String str,char a){
        int count =0; 
        for (int j=0;j<str.length();j++){
            if(str.charAt(j)==a){
                count=count+1;

            }
        }
        return count;
       
    }
    public static void main(String[] args) {
        
        Scanner sc=new Scanner (System.in);
        System.out.println("enter a string ");
        String a=sc.nextLine();
        System.out.println("enter the character u want ");
        char s=sc.next().charAt(0);
        int h=count(a, s);
        System.out.println("the count is "+h);
        sc.close();


        


    }
}
