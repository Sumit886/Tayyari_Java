package strings;
import java.util.Scanner;

public class StringPassByValue {
    public static void change(String s){
        s="Sohan Kumar";
        System.out.println(s);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s="Sumit Kumar";
        System.out.println(s);
        change(s);
        System.out.print(s);

    }
}
