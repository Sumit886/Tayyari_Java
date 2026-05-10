package recursion;

import java.util.Scanner;

public class print_1to_n {
    static int n;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number:");
        n = sc.nextInt();
        print(1);
    }

    public static void print(int x) {
        if (x > n)
            return;  // Base condition
        System.out.print(x + " ");
        print(x + 1); // Recursive call
    }
}



