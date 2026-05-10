package JavaLab;
import java.util.*;
import java.util.Arrays;


public class SecondLargestInAArrays {
    public static void main(String[] args) {

        int[] arr = {6, 4, 5, 6, 9, 8, 2};
        int max = arr[0];
        int i;
        for (i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];


            }
        }
        int smax = arr[0];
        for (i = 0; i < arr.length; i++) {
            if (arr[i] > smax && arr[i] < max)
                smax = arr[i];
        }


        System.out.print("max:" + max +  " smax:" + smax);

    }
}
