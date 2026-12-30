import java.util.Scanner ;
public class que4 {
    public static double min(double[] arr){
        double a=arr[0];
        for (int i=0;i<arr.length;i++){
            if(arr[i]<a){
                a=arr[i];
            }
        }
        return a;

    }

    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        System.out.println("enter the elements of the arrays");
        double[] arr=new double[10];
        for (int i=0;i<10;i++){
            arr[i]=sc.nextDouble();
        }
        double m=min(arr);
        System.out.println("the minimum element in the array is "+m);
        sc.close();

    }
}