
import java.util.*;

public class PalindromeOptimized {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int n = sc.nextInt();

        int divisor = 1;

        while (n / divisor >= 10) {
            divisor = divisor * 10;
        }

        boolean palindrome = true;

        while (n > 0) {

            int first = n / divisor;

            int last = n % 10;

            if (first != last) {
                palindrome = false;
                break;
            }

            n = (n % divisor) / 10;

            divisor = divisor / 100;
        }

        if (palindrome) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }
    }
}
