//713. Subarray Product Less Than K
package Medium;

import java.util.Scanner;

public class Subarray_Product_Less_Than_K{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int k=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int left=0;
        int ct=0;
        int product=1;
        for(int right=0;right<n;right++){
            product*=arr[right];
            while(product>=k && left<=right){
                product/=arr[left];
                left++;
            }
            ct+=(right-left+1);
        }System.out.print("Subarrays product less that k : "+ct);
        sc.close();
    }
}
// Example 1:

// Input: nums = [10,5,2,6], k = 100
// Output: 8
// Explanation: The 8 subarrays that have product less than 100 are:
// [10], [5], [2], [6], [10, 5], [5, 2], [2, 6], [5, 2, 6]
// Note that [10, 5, 2] is not included as the product of 100 is not strictly less than k.
// Example 2:

// Input: nums = [1,2,3], k = 0
// Output: 0

// 4
// 100
// 10 5 2 6
// Subarrays product less that k : 8