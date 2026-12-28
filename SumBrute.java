
import java.util.*;

public class SumBrute {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int n = sc.nextInt();

        String str = String.valueOf(n);

        int sum = 0;

        for (int i = 0; i < str.length(); i++) {

            int digit = str.charAt(i) - '0';

            sum = sum + digit;
        }

        System.out.println("Sum of digits: " + sum);
    }
}
