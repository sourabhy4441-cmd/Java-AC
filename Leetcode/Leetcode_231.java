import java.util.*;
public class Leetcode_231{
    public static boolean isPowerOfTwo(int n){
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


        // if(n<=0){
        //     return false;
        // }
    
        // while(n%2==0){
        //     n=n/2;
        // }
        // if(n == 1){
        //     return true;
        // }
        // return false;


        if(n<=0){
            return false;
        }
        if(n==1){
            return true;
        }
        else{
            while(true){
                if(n%2==0 || n ==1){
                    if(n==1){
                        return true;
                    }
                    n=n/2;
                }
                else{
                    return false;
                }
            }
        } 

    }
    public static void main(String[] args){
        int n = 16;
        System.out.println(isPowerOfTwo(n));
    }
}