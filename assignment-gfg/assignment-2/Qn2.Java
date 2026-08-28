import java.util.Scanner;

public class ArrayUtility {
    static int maxElement(int[] a) {
        int m = a[0];
        for (int x : a) if (x > m) m = x;
        return m;
    }

    static int minElement(int[] a) {
        int m = a[0];
        for (int x : a) if (x < m) m = x;
        return m;
    }

    static int sumArray(int[] a) {
        int s = 0;
        for (int x : a) s += x;
        return s;
    }

    static double avgArray(int[] a) {
        return (double) sumArray(a) / a.length;
    }

    static void searchElement(int[] a, int x) {
        System.out.print(x + " found at indices:");
        boolean found = false;
        for (int i = 0; i < a.length; i++) {
            if (a[i] == x) {
                System.out.print(" " + i);
                found = true;
            }
        }
        if (!found) System.out.print(" None");
        System.out.println();
    }

    static int countOccurrences(int[] a, int x) {
        int c = 0;
        for (int y : a) if (y == x) c++;
        return c;
    }

    static void reverseArray(int[] a) {
        for (int i = 0; i < a.length / 2; i++) {
            int t = a[i];
            a[i] = a[a.length - 1 - i];
            a[a.length - 1 - i] = t;
        }
    }

    static int secondLargest(int[] a) {
        int first = Integer.MIN_VALUE, second = Integer.MIN_VALUE;
        for (int x : a) {
            if (x > first) {
                second = first;
                first = x;
            } else if (x > second && x != first) {
                second = x;
            }
        }
        return second;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        int x = sc.nextInt();
        System.out.println("Maximum: " + maxElement(a));
        System.out.println("Minimum: " + minElement(a));
        System.out.println("Sum: " + sumArray(a));
        System.out.println("Average: " + String.format("%.2f", avgArray(a)));
        searchElement(a, x);
        System.out.println("Occurrences of " + x + ": " + countOccurrences(a, x));
        System.out.println("Second Largest: " + secondLargest(a));
        reverseArray(a);
        System.out.print("Reversed Array:");
        for (int y : a) System.out.print(" " + y);
    }
}
