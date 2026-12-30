// //What will be the output for the following program?
// //public class practice
// //
// public class practice
// {
//     public static void main(String[] args){
//         System.out.println(-1>>>30);
//     }

// }

// // 
public static int change (int a, int b) {
            a=a* 2;
            b=b*2;
            System.out.println(a+"\t"+ b);
return a;
}

public static void main (String[] args) {
 int a=1, b= 2;
a=a* 2;
b=b*2;
b=change(a,b);
a=a *2;
b=b*2;
a=change(a, b);
System.out.println(a+"\t"+ b);}