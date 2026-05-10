package strings;
import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        String s=sc.nextLine();
        int i=0;
        int j=s.length()-1;
        boolean isPalindrome=true;
        while(i<=j){
            if(s.charAt(i)!=s.charAt(j))
                isPalindrome =false;

        i++;
        j--;
        }
        if(isPalindrome)System.out.print("yes! this is palindrome ");
        else{
            System.out.print("No,this is not palindrome" );

        }



    }
}
