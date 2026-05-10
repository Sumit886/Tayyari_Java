package JavaLab;
import java.util.Scanner;

public class MarksScored {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Maths marks:");
        int Maths=sc.nextInt();

        System.out.print("Enter Physics marks:");
        int Physics=sc.nextInt();


        System.out.print("Enter Chemistry marks:");
        int Chemistry=sc.nextInt();

        System.out.print("Enter English marks:");
        int English=sc.nextInt();


        System.out.print("Enter IT marks:");
        int IT=sc.nextInt();

        int Total=(Maths+Physics+Chemistry+English+IT);
        System.out.print(Total+" ");
        System.out.println();



        if(Total>=400)
            System.out.print("Grade :O");
        else if(Total>=300&&Total<400)
            System.out.print("Grade :E");
        else if(Total>=250&&Total<300)
            System.out.print("Grade :A");
        else if(Total>=200&&Total<250)
            System.out.print("Grade :B");
        else
            System.out.print("Grade :F");


    }
}
