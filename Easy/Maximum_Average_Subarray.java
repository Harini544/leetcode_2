// 643. Maximum Average Subarray I
package Easy;
import java.util.*;
public class Maximum_Average_Subarray {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int k=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int sum=0;
        for(int i=0;i<k;i++){
            sum+=arr[i];
        }int max=sum;
        for(int i=k;i<n;i++){
            sum=sum+arr[i]-arr[i-k];
            if(sum>max){
                max=sum;
            }
        }
        double res=(double)max/k;
        System.out.print("Maximum Average Subarray : "+res);
        sc.close();
    }

}

// Example 1:

// Input: nums = [1,12,-5,-6,50,3], k = 4
// Output: 12.75000
// Explanation: Maximum average is (12 - 5 - 6 + 50) / 4 = 51 / 4 = 12.75
// Example 2:

// Input: nums = [5], k = 1
// Output: 5.00000

// 6
// 4
// 1 12 -5 -6 50 3
// Maximum Average Subarray : 12.75