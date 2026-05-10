package recursion;

public class look_and_saypattern {

    public static void main(String[] args) {
        look_and_saypattern obj = new look_and_saypattern();
        System.out.println(obj.countAndSay(5)); // You can change number here (1,2,3,4,5,...)
    }

    public String countAndSay(int n) {
        if (n == 1) return "1";  // Base case

        String s = countAndSay(n - 1); // Recursive call
        String ans = "";

        int i = 0, j = 0;

        while (j < s.length()) {
            if (s.charAt(i) == s.charAt(j)) {
                j++;
            } else {
                int freq = j - i;
                ans += freq;
                ans += s.charAt(i);
                i = j;
            }
        }

        // Handle the last group (since else won't run for last set)
        int freq = j - i;
        ans += freq;
        ans += s.charAt(i);

        return ans;
    }
}
