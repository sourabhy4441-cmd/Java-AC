import java.util.*;
public class Leetcode_69{
    public static int mysqrt(int n){
        int left = 0;
        int right = n;
        int ans  =0;
        while(left<=right){
            int mid = left +(right-left)/2;
            if(n==1){
                return 1;
            }
            if(mid <= n/mid && mid != 0){
                ans = mid;
                left =mid+1;
            }
            else{
                right = mid -1;
            }
        }
        return ans;
    }
    public static void main(String[] args){
        int n = 8;
        int ans = mysqrt(n);
        System.out.println(ans);
    }
}