import java.util.Scanner;
public class que6 {
    public static void readarray(int arr[],Scanner sc){
        System.out.println("enter the element of "+arr.length+"legth ");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();

        }
    }
    public static int findmax(int arr[]){
        int a=arr[0];
        for (int i=0;i<arr.length;i++){
            if (arr[i]>a){
                a=arr[i];

            }
        }
        return a;


    }
    public static int findmin(int arr[]){
        int b=arr[0];
        for (int i=0;i<arr.length;i++){
            if (arr[i]<b){
                b=arr[i];
            }
        }
        return b;        

    }
    public static int countoccurence(int arr[],int c){
        int count =0;
        int n=c;
        for (int i=0;i<arr.length;i++){
            if (arr[i]==n){
                count++;
            }
        }
        return count;
    }
    public static int positionofmaxvalue(int arr[]) {
        int a=arr[0];
        int t=0;
        for (int i=0;i<arr.length;i++){
            if (arr[i]>a){
                a=arr[i];
                t=i;
            }
            else if (arr[i]==a){
                continue;
            }
        }
        return t+1;
        
    }
    public static int positionofmin(int arr[]) {
        int a=arr[0];
        int p=0;
        for (int i=1;i<arr.length;i++){
            if (arr[i]<=a){
                a=arr[i];
                p=i;
            
            }
        }
        return p+1;
    }
        

    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        System.out.println("enter the size of the array");
        int n=sc.nextInt();
        int arr[]=new int [n];
        readarray(arr,sc);
        int max=findmax(arr);  
        System.out.println("the maximum value in the array is "+ max);    
        int q=countoccurence(arr,max);
        System.out.println("the element occurs "+q+" times");
        int k=positionofmaxvalue(arr);
        System.out.println("the first position of max value is "+k);

        int min=findmin(arr); 
        System.out.println("the min value in the array "+ min);
        int t=countoccurence(arr,min);
        System.out.println("the element occurs "+t+" times");
        int g=positionofmin(arr);
        System.out.println( "the last posotion of min value is "+g);


        // System.out.println("enter the element to count its occurrence");
        // int element=sc.nextInt();
        // int q=countoccurence(arr);
        // System.out.println("the element occurs "+q+" times");
        
       






    }
}
