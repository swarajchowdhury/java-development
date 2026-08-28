import java.util.Scanner;

public class NumberAnalyzer {
    static int countDigits(int n) {
        if (n == 0) return 1;
        int c = 0;
        while (n > 0) {
            c++;
            n /= 10;
        }
        return c;
    }

    static int sumDigits(int n) {
        int s = 0;
        while (n > 0) {
            s += n % 10;
            n /= 10;
        }
        return s;
    }

    static int productDigits(int n) {
        if (n == 0) return 0;
        int p = 1;
        while (n > 0) {
            p *= n % 10;
            n /= 10;
        }
        return p;
    }

    static int reverseNumber(int n) {
        int r = 0;
        while (n > 0) {
            r = r * 10 + n % 10;
            n /= 10;
        }
        return r;
    }

    static boolean isPalindrome(int n) {
        return n == reverseNumber(n);
    }

    static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println("Number of digits: " + countDigits(n));
        System.out.println("Sum of digits: " + sumDigits(n));
        System.out.println("Product of digits: " + productDigits(n));
        System.out.println("Reverse: " + reverseNumber(n));
        System.out.println("Palindrome: " + (isPalindrome(n) ? "Yes" : "No"));
        System.out.println("Prime: " + (isPrime(n) ? "Yes" : "No"));
    }
}
