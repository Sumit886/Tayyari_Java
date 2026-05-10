package JavaLab;
import java.util.Scanner;

public class EligibleforVote {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter a number:");
        int age =sc.nextInt();
        if(age>=18)
            System.out.print(" Yes Eligible to vote !!");
        else
            System.out.print("Not eligible for vote");


    }
}
