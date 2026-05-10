package JavaLab;
import java.util.*;

public class SumInASingleDigit {
    public static void main(String[] args) {

    int num=36;
    int sum=num%9;
    if(num==0){
        System.out.println("sum=0");
    }
    else if(sum==0)
        System.out.println("sum=9");
    else
        System.out.println("sum= "+sum);
    }
}
