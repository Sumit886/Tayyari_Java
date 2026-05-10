package recursion;
import java.util.Scanner;

public class a_power_raised_to_b_efficient_way {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter base:");
        int a =sc.nextInt();
        System.out.print("Enter power:");
        int b =sc.nextInt();
        int result=pow(a,b);
        System.out.print(a+ " raised to the power" + b + "is" + result);

    }
    public static int pow(int a,int b) {
        if (b == 0) return 1;

        int call = pow(a, b / 2);
        if (b % 2 == 0) return call * call;
        else return a * call * call;

    }
}
