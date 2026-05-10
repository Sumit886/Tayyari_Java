package recursion;
import java.util.*;
import java.util.Scanner;

public class Ap_Gp {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a =2,d=3;
        System.out.println("Enter number of terms:");
        int n=sc.nextInt();
        for(int i=1;i<=n;i++){
            System.out.print(a+" ");
            a=a+d;

        }
    }

}
