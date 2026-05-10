package JavaLab;
import java.util.*;
import java.util.Arrays;

public class Biggest4DigNumber {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] A = new int[6];
        System.out.println("Enter your number: ");
        for(int i = 0 ; i<6; i++){
            A[i] = sc.nextInt();
        }

        Arrays.sort(A);

        int i = 0;
        int j = 0;
        for(i=0;i<6;i++){
            if(A[i]!=0)
                break;
        }

        int temp = A[i];
        A[i] = A[j];
        A[j] = temp;

        System.out.println("smallest 4 digit number is: ");

        for(i = 0;i<4;i++){
            System.out.print(A[i]+" ");
        }
    }
}