//42. Trapping Rain Water
package Hard;
import java.util.*;
public class Trapping_Rain_Water{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int left=0;
        int right=n-1;
        int leftmax=0;
        int rightmax=0;
        int res=0;
        while(left<right){
            if(arr[left]<arr[right]){
                if(arr[left]>leftmax){
                    leftmax=arr[left];
                }else{
                    res+=leftmax-arr[left];
                }
                left++;
            }else{
                if(arr[right]>rightmax){
                    rightmax=arr[right];
                }else{
                    res+=rightmax-arr[right];
                }
                right--;
            }
        }
        System.out.print(res);
        sc.close();
       
    }

}
// 12
// 0 1 0 2 1 0 1 3 2 1 2 1
// 6

// Input: height = [0,1,0,2,1,0,1,3,2,1,2,1]
// Output: 6
// Explanation: The above elevation map (black section) is represented by array [0,1,0,2,1,0,1,3,2,1,2,1]. In this case, 6 units of rain water (blue section) are being trapped.
// Example 2:

// Input: height = [4,2,0,3,2,5]
// Output: 9
 