package strings;
import java.util.Scanner;


public class BuiltInMethods {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s="sumit kumar";
        System.out.println(s.indexOf('m'));
        System.out.println(s.lastIndexOf('u'));
        System.out.println(s.toLowerCase());
        System.out.println(s.toUpperCase());

        String str="harshita";

        System.out.println(str.contains("arsh"));
        if(str.contains("harsh"))System.out.println("happy");
        System.out.println(str.startsWith("arsh"));
        System.out.println(str.contains("arsh"));
        str.toUpperCase();//directly upper case m convert nhi hota h s=str.toUpperCase() ye hota toh ho jayaega ya syso(s.toUpperCse()) hota toh chalega
        System.out.println(str);

    }
}
