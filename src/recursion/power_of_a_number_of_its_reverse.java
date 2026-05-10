package recursion;
import java.util.Scanner;

public class power_of_a_number_of_its_reverse {

    public static int pow(int a,int b){
        if(b==0)return 1;
        int call=pow(a,b/2);
        if(b%2==0)return call*call;
        else return a*call*call;

    }
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter base:");
        int a =sc.nextInt();
        System.out.print("Enter power:");
        int b =sc.nextInt();
        int result=pow(a,b);
        System.out.print(a + "raised to power " +b+ "is " +result);


    }


}
