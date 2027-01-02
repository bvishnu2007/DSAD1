
import java.util.Arrays;

class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {

        int[] arr = new int[1000];
        int k = 0;

        for (int i = 0; i < nums1.length; i++) {

            boolean found = false;

            for (int x = 0; x < k; x++) {
                if (arr[x] == nums1[i]) {
                    found = true;
                    break;
                }
            }

            if (found) {
                continue;
            }

            for (int j = 0; j < nums2.length; j++) {

                if (nums1[i] == nums2[j]) {

                    arr[k] = nums1[i];
                    k++;

                    break;
                }
            }
        }

        return Arrays.copyOf(arr, k);
    }
}
