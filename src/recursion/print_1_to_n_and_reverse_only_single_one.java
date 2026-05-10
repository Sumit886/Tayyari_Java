package recursion;
import java.util.Scanner;


public class print_1_to_n_and_reverse_only_single_one {
    static int n;

    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter a number:");
        int n =sc.nextInt();
        print(n);

    }
     public static void print(int n){
        if(n==0)return;
        System.out.print(n+" ");
        print(n-1);
        if(n!=1)
            System.out.print(n+" ");


     }
}
