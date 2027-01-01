import java.util.*;
public class Leetcode_326{
    public static boolean isPowerOfThree(int n){
        // if(n<=0){
        //     return false;
        // }
        // while(n>1){
        //     if(n%2!=0){
        //         return false;
        //     }
        //     n/=2;
        // }
        // return true;



        if(n<=0){
            return false;
        }
        else{
            while(true){
                if(n%3==0 || n ==1){
                    if(n ==1){
                        return true;
                    }
                    n=n/3;
                }
                else{
                    return false;
                }
            }
        }
    }
    public static void main(String[] args){
        int n = 27;
        System.out.println(isPowerOfThree(n));
    }
}