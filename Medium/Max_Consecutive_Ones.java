//1004. Max Consecutive Ones III
package Medium;
import java.util.*;
public class Max_Consecutive_Ones {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int k=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int ml=0;
        int zc=0;
        int l=0;
        for(int r=0;r<n;r++){
            if(arr[r]==0){
                zc++;
            }
            while(zc>k){
                if(arr[l]==0){
                    zc--;
                }l++;
            }
            int len=r-l+1;
            if(len>ml){
                ml=len;
            }
        }
        System.out.print("Max Consecutive Ones III : "+ml);
        sc.close();

    }
}
// 11
// 2
// 1 1 1 0 0 0 1 1 1 1 0
// Max Consecutive Ones III : 6
// Example 1:

// Input: nums = [1,1,1,0,0,0,1,1,1,1,0], k = 2
// Output: 6
// Explanation: [1,1,1,0,0,1,1,1,1,1,1]
// Bolded numbers were flipped from 0 to 1. The longest subarray is underlined.
// Example 2:

// Input: nums = [0,0,1,1,0,0,1,1,1,0,1,1,0,0,0,1,1,1,1], k = 3
// Output: 10
// Explanation: [0,0,1,1,1,1,1,1,1,1,1,1,0,0,0,1,1,1,1]
// Bolded numbers were flipped from 0 to 1. The longest subarray is underlined