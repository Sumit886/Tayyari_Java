package recursion;
import java.util.Scanner;

public class highest_common_factor {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter the first number:");
        int m =sc.nextInt();
        System.out.print("Enter the second number:");
        int n =sc.nextInt();
       int result= highestfactor(m,n);
       System.out.print("highest common factor of "+ m + "and" +n + "is" +result);

    }
    public static int highestfactor(int m,int n){
        int hcf=1;
        for(int i =1;i<n;i++){
            if(m%i==0&&n%i==0)
                hcf=i;
     }
     return hcf;


    }
  }
