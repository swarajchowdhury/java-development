import java.util.Scanner;

public class RecursiveSolver {
    static int sumArray(int[] a, int n) {
        if (n == 0) return 0;
        return a[n - 1] + sumArray(a, n - 1);
    }

    static int maxArray(int[] a, int n) {
        if (n == 1) return a[0];
        int m = maxArray(a, n - 1);
        return a[n - 1] > m ? a[n - 1] : m;
    }

    static String reverseString(String s) {
        if (s.length() <= 1) return s;
        return reverseString(s.substring(1)) + s.charAt(0);
    }

    static boolean isPalindrome(String s) {
        if (s.length() <= 1) return true;
        if (s.charAt(0) != s.charAt(s.length() - 1)) return false;
        return isPalindrome(s.substring(1, s.length() - 1));
    }

    static int power(int x, int n) {
        if (n == 0) return 1;
        return x * power(x, n - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        String str = sc.next();
        int x = sc.nextInt(), p = sc.nextInt();
        System.out.println("Array Sum: " + sumArray(a, n));
        System.out.println("Array Maximum: " + maxArray(a, n));
        System.out.println("Reversed String: " + reverseString(str));
        System.out.println("Palindrome: " + (isPalindrome(str) ? "Yes" : "No"));
        System.out.println(x + "^" + p + ": " + power(x, p));
    }
}
