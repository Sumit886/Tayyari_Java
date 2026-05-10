package recursion;
import java.util.Scanner;

public class reverse_n_to_1 {
    static int n;

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number:");
        int n =sc.nextInt();
        print(n);

    }
    public static void print(int n){
        if(n==0)return;
        System.out.print(n+" ");
        print(n-1);

    }
}
