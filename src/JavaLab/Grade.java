package JavaLab;

import java.util.Scanner;

class Grade {

    void calculate(int m1, int m2, int m3, int m4) {
        int total = m1 + m2 + m3 + m4;
        double percent = (total / 200.0) * 100;

        System.out.println("Total Marks = " + total);
        displayGrade(percent);
    }

    void calculate(int m1, int m2, int m3, int m4, int m5, int m6) {
        int total = m1 + m2 + m3 + m4 + m5 + m6;
        double percent = (total / 100.0) * 100;

        System.out.println("Total Marks = " + total);
        displayGrade(percent);
    }

    void displayGrade(double p) {
        if (p >= 80)
            System.out.println("Grade: A");
        else if (p >= 60)
            System.out.println("Grade: B");
        else if (p >= 40)
            System.out.println("Grade: C");
        else
            System.out.println("Grade: Fail");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Grade g = new Grade();

        System.out.println("Enter marks for 4 subjects:");
        g.calculate(sc.nextInt(), sc.nextInt(), sc.nextInt(), sc.nextInt());

        System.out.println("Enter marks for 6 subjects:");
        g.calculate(sc.nextInt(), sc.nextInt(), sc.nextInt(),
                sc.nextInt(), sc.nextInt(), sc.nextInt());
    }
}