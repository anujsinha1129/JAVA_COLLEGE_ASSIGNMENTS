import java.util.Scanner;
public class que7b {
    public static boolean is_Palimdrom(String str){
        String rev="";
        for(int i=str.length()-1;i>=0;i--){
            rev=rev+str.charAt(i);

        }
        if (str.equals(rev)){
            return true;
        }
        else{
            return false;
        }


    }
    public static void main(String[] args) {
        Scanner sc =new Scanner (System.in);
        System.out.println("enter the string u want to check palimdrom");
        String str=sc.nextLine();
        boolean d=is_Palimdrom(str);
        // System.out.println("the entered string is "+d);
        if (d){
            System.out.println("palimdrom");
        }
        else{
            System.out.println("not palimdrom");
        }
        sc.close();
    }
}
