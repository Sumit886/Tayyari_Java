// Create a calculator to calculate the addition ,subtraction,multiplication,division,modulos,square,root,square root,cube root

package JavaLab;
import java.util.Scanner;
public class BasicCalculator {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            int num1 = 0;
            int num2 = 0;
            int op = 0;
            int i = 0;

            while (i!=1){
                System.out.println("Operations: ");
                System.out.println("1. ADD\n2. SUBTRACTION\n3. PROD\n4. DIVIDE\n5. MOD\n6. Sq.ROOT\n7. Cube ROOT\n8. EXIT");
                System.out.println("Enter which operation you want to do: ");
                op = sc.nextInt();
                switch (op) {
                    case 1:
                        System.out.println("Enter 1st num: ");
                        num1 = sc.nextInt();

                        System.out.println("Enter 2nd num: ");
                        num2 = sc.nextInt();

                        System.out.println("Addition is "+(num1 + num2));
                        break;

                    case 2:
                        System.out.println("Enter 1st num: ");
                        num1 = sc.nextInt();

                        System.out.println("Enter 2nd num: ");
                        num2 = sc.nextInt();
                        System.out.println("Subtraction is "+(num1 - num2));
                        break;

                    case 3:
                        System.out.println("Enter 1st num: ");
                        num1 = sc.nextInt();

                        System.out.println("Enter 2nd num: ");
                        num2 = sc.nextInt();
                        System.out.println("Prod is "+num1 * num2);
                        break;

                    case 4:
                        System.out.println("Enter 1st num: ");
                        num1 = sc.nextInt();

                        System.out.println("Enter 2nd num: ");
                        num2 = sc.nextInt();
                        System.out.println("Division is "+num1 / num2);
                        break;

                    case 5:
                        System.out.println("Enter 1st num: ");
                        num1 = sc.nextInt();

                        System.out.println("Enter 2nd num: ");
                        num2 = sc.nextInt();
                        System.out.println("Modulus is "+num1 % num2);
                        break;

                    case 6:
                        System.out.println("Enter a num: ");
                        num1 = sc.nextInt();

                        System.out.println("Square root is "+num1 * num1);
                        break;

                    case 7:
                        System.out.println("Enter a num: ");
                        num1 = sc.nextInt();
                        System.out.println("Cube root is "+num1 * num1 * num1);
                        break;

                    case 8:
                        i = 1;
                        System.out.println("Exiting..");
                        break;
                    default:
                        System.out.println("Invalid Input!!");
                        break;
                }
            }



        }
    }

