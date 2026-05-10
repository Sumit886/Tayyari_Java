package recursion;
import java.util.Scanner;

public class sum_1_to_n {

    public static int add(int n){
      if(n==0)return 0;
      return n+add(n-1);


    }


    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter the number:");
        int n =sc.nextInt();
        int result =add(n);
        System.out.print("Sum of all numbers is :" + result);

    }

}
