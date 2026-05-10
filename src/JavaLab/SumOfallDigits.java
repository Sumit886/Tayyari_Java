//find sum of all the digits in a number

package JavaLab;
import java.util.Scanner;

public class SumOfallDigits {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter a digit:");
        int num=sc.nextInt();
        int sum=0;

        while(num!=0){
            int digit=num%10;//get last no.
            sum=sum+digit;//add that difit to sum
            num=num/10;
        }

       System.out.println("Sum of all digits in the number"+sum);
    }
}
