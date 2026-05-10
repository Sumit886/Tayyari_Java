package strings;
import java.util.Scanner;

public class IntToString {
    public static void main(String[] args) {

    Scanner sc =new Scanner(System.in);
//    String s="a";
    int n=sc.nextInt();
   String  s="";
   s=s+n;
    System.out.println(s);
     s=Integer.toString(n);
     System.out.println(s.length());
    }

}
