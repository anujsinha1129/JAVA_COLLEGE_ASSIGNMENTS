import java.util.Scanner;
public class que1 {
    public static int findsum( int[] array){
        int s=0;
        for(int i=0;i<array.length;i++){
            s+=array[i];
        }
        return s;
    }
    public static double findavgs(int [] array){
        double avg=0;
        int b=findsum(array);
        avg=b/array.length;
        return avg;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter the number of elements in the array:");
        int n = sc.nextInt();
        int[] array = new int[n];
        System.out.println("Enter the elements of the array:");
        for(int i=0; i<n; i++){ 
            array[i] = sc.nextInt();
        }
        int sum = findsum(array);
        System.out.println("The sum of the elements in the array is: " + sum);

        double avg = findavgs(array);
        System.out.println("The average of the elements in the array is: " + avg);

        sc.close();
    }
    
}
