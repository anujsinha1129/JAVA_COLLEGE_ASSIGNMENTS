import java.util.Scanner;

public class q9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter all the coordiante of the triangle ;x1,y1,x2,y2,x3,y3:");
        float x1 = sc.nextFloat();
        float y1 = sc.nextFloat();
        float x2 = sc.nextFloat();
        float y2 = sc.nextFloat();
        float x3 = sc.nextFloat();
        float y3 = sc.nextFloat();
        float a= (float)Math.sqrt(Math.pow(x2-x1,2) +Math.pow(y2-y1, 2));
        float b= (float)Math.sqrt(Math.pow(x3-x2,2) +Math.pow(y3-y2, 2));
        float c= (float)Math.sqrt(Math.pow(x1-x3,2) +Math.pow(y1-y3, 2));
        float s= (a+b+c)/2;
        float area = (float)Math.sqrt(s*(s-a)*(s-b)*(s-c));
        System.out.println("the area of the triangle is "+area); 
        sc.close();
    }
}
