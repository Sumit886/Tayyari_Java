package JavaLab;
import java.util.Scanner;

public class NewArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter number to search: ");
        int key = sc.nextInt();

        int pos = -1;

        // Find position of the element
        for (int i = 0; i < n; i++) {
            if (arr[i] == key) {
                pos = i;
                break;
            }
        }

        if (pos == -1) {
            System.out.println("Element not found");
        } else {
            int[] arr1 = new int[n - pos];

            int j = 0;
            for (int i = pos; i < n; i++) {
                arr1[j] = arr[i];
                j++;
            }

            System.out.println("New array elements:");
            for (int i = 0; i < arr1.length; i++) {
                System.out.print(arr1[i] + " ");
            }
        }

    }
}
