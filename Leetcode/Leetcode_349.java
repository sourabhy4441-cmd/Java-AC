import java.util.*;
public class Leetcode_349 {
    public int[] intersection(int[] nums1, int[] nums2) {

        Arrays.sort(nums1);
        Arrays.sort(nums2);

        int list[] = new int[nums1.length];

        int i = 0;
        int j = 0;
        int k = 0;

        while (i < nums1.length && j < nums2.length) {

            if (nums1[i] == nums2[j]) {

                if (k == 0 || list[k - 1] != nums1[i]) {
                    list[k] = nums1[i];
                    k++;
                }

                i++;
                j++;
            }
            else if (nums1[i] < nums2[j]) {
                i++;
            }
            else {
                j++;
            }
        }

        return Arrays.copyOf(list, k);
    }

    public static void main(String[] args) {
        Leetcode_349 obj = new Leetcode_349();
        int nums1[] = {1, 2, 2, 1};
        int nums2[] = {2, 2};
        System.out.println(Arrays.toString(obj.intersection(nums1, nums2)));
    }
}
