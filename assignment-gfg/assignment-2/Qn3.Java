import java.util.Scanner;

public class MatrixAnalyzer {
    static int totalSum(int[][] m) {
        int s = 0;
        for (int[] row : m) for (int x : row) s += x;
        return s;
    }

    static void rowSums(int[][] m) {
        for (int i = 0; i < m.length; i++) {
            int s = 0;
            for (int j = 0; j < m.length; j++) s += m[i][j];
            System.out.println("Row " + (i + 1) + ": " + s);
        }
    }

    static void colSums(int[][] m) {
        for (int j = 0; j < m.length; j++) {
            int s = 0;
            for (int i = 0; i < m.length; i++) s += m[i][j];
            System.out.println("Column " + (j + 1) + ": " + s);
        }
    }

    static int mainDiag(int[][] m) {
        int s = 0;
        for (int i = 0; i < m.length; i++) s += m[i][i];
        return s;
    }

    static int secDiag(int[][] m) {
        int s = 0;
        for (int i = 0; i < m.length; i++) s += m[i][m.length - 1 - i];
        return s;
    }

    static int maxElement(int[][] m) {
        int mx = m[0][0];
        for (int[] row : m) for (int x : row) if (x > mx) mx = x;
        return mx;
    }

    static int minElement(int[][] m) {
        int mn = m[0][0];
        for (int[] row : m) for (int x : row) if (x < mn) mn = x;
        return mn;
    }

    static boolean isSymmetric(int[][] m) {
        for (int i = 0; i < m.length; i++)
            for (int j = 0; j < m.length; j++)
                if (m[i][j] != m[j][i]) return false;
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] m = new int[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                m[i][j] = sc.nextInt();
        System.out.println("Total Sum: " + totalSum(m));
        System.out.println();
        System.out.println("Row Sums:");
        rowSums(m);
        System.out.println();
        System.out.println("Column Sums:");
        colSums(m);
        System.out.println();
        System.out.println("Main Diagonal Sum: " + mainDiag(m));
        System.out.println("Secondary Diagonal Sum: " + secDiag(m));
        System.out.println();
        System.out.println("Maximum: " + maxElement(m));
        System.out.println("Minimum: " + minElement(m));
        System.out.println();
        System.out.println("Symmetric Matrix: " + (isSymmetric(m) ? "Yes" : "No"));
    }
}
