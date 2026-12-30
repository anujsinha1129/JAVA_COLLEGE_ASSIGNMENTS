import java.util.Scanner;

// import javax.print.DocFlavor.STRING;

public class que8a {
    public static String is_Valid(String str) {

    int digitCount = 0;

    // check each character
    for (int i = 0; i < str.length(); i++) {
        char ch = str.charAt(i);

        if (ch >= '0' && ch <= '9') {
            digitCount++;
        }
    }

    // conditions
    if (str.length() >= 8 && digitCount % 2 != 0) {
        return "valid password";
    } else {
        return "Invalid password";
    }
}
public static void main(String[] args) {
    Scanner sc=new Scanner (System.in);
    String s=sc.nextLine();
        String v=is_Valid(s);
        System.out.println(v);
    sc.close();
}

}
