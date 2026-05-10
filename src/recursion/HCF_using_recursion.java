package recursion;
import java.util.Scanner;

public class HCF_using_recursion {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter the first number:");
        int a =sc.nextInt();
        System.out.print("Enter the second number:");
        int b =sc.nextInt();
        int result= highestfactor(a,b);
        System.out.print("highest common factor of " + a + " and " + b  + " is " + result);

    }
    public static int highestfactor(int a,int b){

        if(a==0)return b;
        int ans =highestfactor(b%a,a);
        return ans;



    }
}
