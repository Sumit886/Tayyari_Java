package recursion;
import java.util.Scanner;

public class reverse_using_recursion {

    public static int reverse(int n,int r){
        if(n==0)return r;
        return reverse(n/10,r*10+n%10);
    }
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int n =3562;
        reverse(n,0);
        System.out.print (reverse(n,0));

    }

}
