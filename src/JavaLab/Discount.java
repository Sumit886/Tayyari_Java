//2.WAP to design a discount method where user might provide a single or multiple values for a items
package JavaLab;
import java.util.*;

import java.util.Scanner;

class Discount {

    double calculateDiscount(double price) {
        return price * 0.10;
    }

    double calculateDiscount(double p1, double p2) {
        return (p1 + p2) * 0.15;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Discount d = new Discount();

        System.out.print("Enter price of one item: ");
        double price = sc.nextDouble();
        System.out.println("Discount = " + d.calculateDiscount(price));

        System.out.print("Enter prices of two items: ");
        double p1 = sc.nextDouble();
        double p2 = sc.nextDouble();
        System.out.println("Discount = " + d.calculateDiscount(p1, p2));
    }
}