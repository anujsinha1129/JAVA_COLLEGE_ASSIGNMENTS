import java.util.Scanner ;
public class que3 {
    public static void readArray(int[] arr){
        Scanner sc=new Scanner (System.in);
        System.out.println("enter 10 integrs");

        for (int i =0;i<10;i++){
            arr[i]=sc.nextInt();

        }
        sc.close();
        
    }
    public static int countoccurence(int[] arr,int n){
        int count=0;
        for (int i =0;i<10;i++){
            if (arr[i]==n){
                count++;
            }

        }
        System.out.println("the no. of occurence is "+count);
        return count;

    }

    

    public static void main(String[] args) {
        int arr[]=new int[10];

        readArray(arr);

        System.out.println("enter the no. u want to search ");
        Scanner sc=new Scanner (System.in); 
        int n=sc.nextInt();


        countoccurence(arr,n);
        System.out.println("the no. of occurence is "+countoccurence(arr,n));
        

        sc.close();
        }
}