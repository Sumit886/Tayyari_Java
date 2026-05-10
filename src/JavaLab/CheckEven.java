package JavaLab;
import java.util.Scanner;
public class CheckEven {
    public static void main(String[] args) {
        int num = 0;
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number");
        num = sc.nextInt();

        if (num % 2 == 0) {
            System.out.println(num + " is even");
        } else {
            System.out.printf(num + " is odd");
        }

    }
}
