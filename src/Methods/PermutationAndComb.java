package Methods;
import java.util.Scanner;


public class PermutationAndComb {

    public static int factorial(int x) {
        int f = 1;
        for (int i = 1; i <= x; i++) {
            f = f * i;

        }
        return f;

    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the value of n:");
        int n=sc.nextInt();
        System.out.println("enter the value of r:");
        int r=sc.nextInt();

        int nCr=factorial(n)/(factorial(n-r)*factorial(r));
        int nPr=factorial(n)/(factorial(n-r));
        System.out.println(nCr);
        System.out.println(nPr);

    }

}