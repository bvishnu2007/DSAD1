public class Minimum1 {
    public static void main(String[] args) {

        int[] arr = {2, 1, 5, 1, 3, 2};
        int k = 3;

        int sum = 0;
        int minSum = Integer.MAX_VALUE;
        int j = 0;

        for (int i = 0; i < arr.length; i++) {

            sum = sum + arr[i];

            if (i - j + 1 == k) {

                minSum = Math.min(minSum, sum);

                sum = sum - arr[j];

                j++;
            }
        }

        System.out.println(minSum);
    }
}