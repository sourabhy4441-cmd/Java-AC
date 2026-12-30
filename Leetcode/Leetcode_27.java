import java.util.*;
public class Leetcode_27{
    public static int removeElements(int[] nums,int val){
        int k=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]!= val){
                nums[k] = nums[i];
                k++;
            }
        }
        return k;
    }

    public static void main(String[] args){
        int nums[] = {3,2,2,3};
        int val = 3;
        int k = removeElements(nums, val);
        System.out.println(Arrays.toString(Arrays.copyOf(nums, k)));
        System.out.println(k);
    }
}