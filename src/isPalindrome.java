import java.util.Scanner;

public class isPalindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        boolean is = false;

        for (int i = 0; i < s.length() / 2; i++) {
            if (s.charAt(i) != s.charAt(s.length() - i - 1)) {
                is = true;
                break; // no need to check further
            }
        }

        if (is) {
            System.out.println("Not palindrome");
        } else {
            System.out.println("Palindrome");
        }

        sc.close();
    }
}