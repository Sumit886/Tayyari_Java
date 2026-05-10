package strings;
import java.util.Scanner;


public class CreateCompareInbuilt {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    String a="sumit";
    String b="sumitabh";
    int i=0;
    int result=0;
    for( i=0;i<Math.min(a.length(),b.length());i++){
        if(a.charAt(i)!=b.charAt(i)) {
            result = a.charAt(i) - b.charAt(i);
            break;
           }
        }
        if(result==0){
            result=a.length()-b.length();

        }
        System.out.println(result);






}

    }
