class Main {
    public static void main(String[] args) {

        int[] arr = {2, 3, 1, 2, 4, 3};
        int k = 7;

        int minLength = Integer.MAX_VALUE;

        for (int i = 0; i < arr.length; i++) {

            int sum = 0;

            for (int j = i; j < arr.length; j++) {

                sum = sum + arr[j];

                if (sum >= k) {

                    int length = j - i + 1;

                    if (length < minLength) {
                        minLength = length;
                    }

                    break;
                }
            }
        }

        if (minLength == Integer.MAX_VALUE) {
            System.out.println(0);
        } else {
            System.out.println(minLength);
        }
    }
}