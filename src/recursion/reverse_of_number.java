package recursion;
import java.util.Scanner;

public class reverse_of_number {

    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int n =2345;
        int r=0;
        while(n!=0){
            r=r*10+(n%10);
            n=n/10;

        }
        System.out.print(r);

    }
}


