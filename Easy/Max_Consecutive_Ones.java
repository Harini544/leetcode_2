//485. Max Consecutive Ones
package Easy;
import java.util.*;
public class Max_Consecutive_Ones {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int max=0;
        int ct=0;
        for(int i=0;i<n;i++){
            if(arr[i]==1){
                ct++;
                if(max<ct){
                    max=ct;
                }
            }else{
                ct=0;
            }
        }System.out.print("Max Consecutive Ones : "+max);
        sc.close();
    }
}
// 6
// 1 1 0 1 1 1
// Max Consecutive Ones : 3

// Example 1:

// Input: nums = [1,1,0,1,1,1]
// Output: 3
// Explanation: The first two digits or the last three digits are consecutive 1s. The maximum number of consecutive 1s is 3.
// Example 2:

// Input: nums = [1,0,1,1,0,1]
// Output: 2