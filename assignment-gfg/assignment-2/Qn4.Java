import java.util.Scanner;

public class StringAnalyzer {
    static int vowelCount(String s) {
        int c = 0;
        for (char ch : s.toLowerCase().toCharArray())
            if ("aeiou".indexOf(ch) >= 0) c++;
        return c;
    }

    static int consonantCount(String s) {
        int c = 0;
        for (char ch : s.toLowerCase().toCharArray())
            if (Character.isLetter(ch) && "aeiou".indexOf(ch) < 0) c++;
        return c;
    }

    static int digitCount(String s) {
        int c = 0;
        for (char ch : s.toCharArray())
            if (Character.isDigit(ch)) c++;
        return c;
    }

    static int spaceCount(String s) {
        int c = 0;
        for (char ch : s.toCharArray())
            if (ch == ' ') c++;
        return c;
    }

    static int specialCount(String s) {
        int c = 0;
        for (char ch : s.toCharArray())
            if (!Character.isLetterOrDigit(ch) && ch != ' ') c++;
        return c;
    }

    static int wordCount(String s) {
        String[] words = s.trim().split("\\s+");
        return words.length;
    }

    static boolean isPalindrome(String s) {
        s = s.toLowerCase().replaceAll("\\s+", "");
        int i = 0, j = s.length() - 1;
        while (i < j) {
            if (s.charAt(i) != s.charAt(j)) return false;
            i++; j--;
        }
        return true;
    }

    static char mostFrequent(String s) {
        int[] freq = new int[256];
        for (char ch : s.toLowerCase().toCharArray()) freq[ch]++;
        int max = 0; char res = ' ';
        for (int i = 0; i < 256; i++) {
            if (freq[i] > max && Character.isLetterOrDigit(i)) {
                max = freq[i]; res = (char) i;
            }
        }
        return res;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        System.out.println("Vowels: " + vowelCount(s));
        System.out.println("Consonants: " + consonantCount(s));
        System.out.println("Digits: " + digitCount(s));
        System.out.println("Spaces: " + spaceCount(s));
        System.out.println("Special Characters: " + specialCount(s));
        System.out.println("Words: " + wordCount(s));
        System.out.println("Palindrome: " + (isPalindrome(s) ? "Yes" : "No"));
        char mf = mostFrequent(s);
        int freq = 0;
        for (char ch : s.toLowerCase().toCharArray()) if (ch == mf) freq++;
        System.out.println("Most Frequent Character: " + mf);
        System.out.println("Frequency: " + freq);
    }
}
