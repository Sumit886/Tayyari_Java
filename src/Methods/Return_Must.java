package Methods;
import java.util.Scanner;

public class Return_Must {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int a=sc.nextInt();
        int b= sc.nextInt();
        int c=sc.nextInt();
        System.out.println(returnismust(a,b,c));
    }

    private static int returnismust(int a,int b, int c) {
        if(a>b && a>c)return a;
        else if(b>a&&b>c)return b;
        else return c;
    }
}
