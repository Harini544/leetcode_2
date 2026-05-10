//167. Two Sum II - Input Array Is Sorted
package Medium;
import java.util.*;
public class Two_sum_2 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int[] res=new int[2];
        int tar=sc.nextInt();
        int l=0;
        int r=n-1;
        while(l<r){
            int sum=arr[l]+arr[r];
            if(sum==tar){
                
                res[0]=l+1;
                res[1]=r+1;
                break;
                //System.out.print("Two sum is : "+ "["+(l+1) +","+ (r+1)+"]");
            }else if(sum<tar){
                l++;
            }else{
                r--;
            }
        }System.out.print("["+res[0]+","+res[1]+"]");
        
        sc.close();
    }
}
// 4
// 2 7 11 15
// 9
// [1,2]

// Example 1:

// Input: numbers = [2,7,11,15], target = 9
// Output: [1,2]
// Explanation: The sum of 2 and 7 is 9. Therefore, index1 = 1, index2 = 2. We return [1, 2].
// Example 2:

// Input: numbers = [2,3,4], target = 6
// Output: [1,3]
// Explanation: The sum of 2 and 4 is 6. Therefore index1 = 1, index2 = 3. We return [1, 3].
// Example 3:

// Input: numbers = [-1,0], target = -1
// Output: [1,2]
// Explanation: The sum of -1 and 0 is -1. Therefore index1 = 1, index2 = 2. We return [1, 2].
 