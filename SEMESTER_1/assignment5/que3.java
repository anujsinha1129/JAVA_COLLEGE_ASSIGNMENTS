// // package assignment5;
// // import java.util.*;
// // public class que3 {
// //     public static void main(String[] args) {
        
    
// //     Scanner sc = new Scanner(System.in);
// //     System.out.println("enter the no. u want to check..  ");
// //     int a=sc.nextInt();
// //     int c=a;
// //     int sum=0;
// //     for(int i=a;a>0;i=a/10){
// //         int s=i%10;
// //         int d = 1;
// //         while (s>=1){
// //             d=d*s;
// //             s=s-1;

// //         }
// //         sum=sum+d;
// //     }
// //     if (sum==c){
// //         System.out.println("this is a strong no.");
// //     }
// //     else{
// //         System.out.println("this is not a strong no.");
// //     }
// //     sc.close();
// //     }
    

// // }

// package assignment5;
// import java.util.*;

// public class que3 {
//     public static void main(String[] args) {

//         Scanner sc = new Scanner(System.in);
//         System.out.println("enter the no. u want to check..");
//         int a = sc.nextInt();

//         int c = a;
//         int sum = 0;

//         // Correct FOR loop
//         for (int i = a; a > 0; i = i / 10) {

//             int s = i % 10;
//             int d = 1;   // reset factorial

//             while (s >= 1) {
//                 d = d * s;
//                 s--;
//             }

//             sum = sum + d;
//         }

//         if (sum == c) {
//             System.out.println("this is a strong no.");
//         } else {
//             System.out.println("this is not a strong no.");
//         }

//         sc.close();
//     }
// }
// package assignment5;
import java.util.*;

public class que3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("enter the no. u want to check..");
        int a = sc.nextInt();

        int c = a;
        int sum = 0;

        
        for (int i = a; i > 0; i = i / 10) {

            int s = i % 10;  // last digit
            int d = 1;

            while (s >= 1) {
                d = d * s;
                s--;
            }

            sum = sum + d;
        }

        if (sum == c) {
            System.out.println("this is a strong no.");
        } else {
            System.out.println("this is not a strong no.");
        }

        sc.close();
    }
}
