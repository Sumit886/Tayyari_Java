package recursion;

public class Tower_of_Hanoi{
    public static void main(String[] args) {
        hanoi(6,'A','B','C');

    }

    private static void hanoi(int n, char a, char b, char c) {
        if(n==0)return;
        hanoi(n-1,a,c,b);
        System.out.println(a+"-->"+c);
        hanoi(n-1,b,a,c);

    }
}
