//239. Sliding Window Maximum
package Hard;
import java.util.*;
public class Sliding_Window_Maximum{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int k=sc.nextInt();
        int[] arr=new int[n];
        int[] res=new int[n-k+1];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        Deque <Integer> dq=new LinkedList<>();
        for(int i=0;i<n;i++){
            if(!dq.isEmpty() && dq.peekFirst()==i-k){
                dq.pollFirst();
            }
            while(!dq.isEmpty() && arr[dq.peekLast()]<arr[i]){
                dq.pollLast();
            }
            dq.offerLast(i);
            if(i>=k-1){
                res[i-k+1]=arr[dq.peekFirst()];
            }
        }
        System.out.print(Arrays.toString(res));
        sc.close();
    }

}
// 8
// 3
// 1 3 -1 -3 5 3 6 7
// [3, 3, 5, 5, 6, 7]
// class Solution {
//     public int[] maxSlidingWindow(int[] nums, int k) {
//         int n=nums.length;
//         int left=0;
//         int max=nums[0];
//         int[] res=new int[n-k+1];
//         for(int i=0;i<k;i++){
//             if(nums[i]>max){
//                 max=nums[i];
//             }    
//         }res[0]=max;
//         for(int r=k;r<n;r++){
//             left++;
//             if(nums[left-1]==max){
//                 max=nums[left];
//                 for(int i=left;i<=r;i++){
//                     if(nums[i]>max){
//                         max=nums[i];
//                     }
//                 }
//             }
//             else if(nums[r]>max){
//                 max=nums[r];
                
//             }
//             res[left]=max;
//         }
//         return res;
//     }
// }

// Example 1:

// Input: nums = [1,3,-1,-3,5,3,6,7], k = 3
// Output: [3,3,5,5,6,7]
// Explanation: 
// Window position                Max
// ---------------               -----
// [1  3  -1] -3  5  3  6  7       3
//  1 [3  -1  -3] 5  3  6  7       3
//  1  3 [-1  -3  5] 3  6  7       5
//  1  3  -1 [-3  5  3] 6  7       5
//  1  3  -1  -3 [5  3  6] 7       6
//  1  3  -1  -3  5 [3  6  7]      7
// Example 2:

// Input: nums = [1], k = 1
// Output: [1]