//11. Container With Most Water
package Medium;
import java.util.*;
public class Container_With_Most_Water {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] height=new int[n];
        for(int i=0;i<n;i++){
            height[i]=sc.nextInt();
        }
        int left=0,max=0;
        int right=height.length-1;
        while(left<right){
            int min=Math.min(height[left],height[right]);
            int width=right-left;
            int area=min*width;
            max=Math.max(max,area);
            if(height[left]<height[right]){
                left++;
            }else{
                right--;
            }
        }System.out.print("Maximum area : "+max);
        sc.close();
    }
}
// 9
// 1 8 6 2 5 4 8 3 7
// Maximum area : 49

// Input: height = [1,8,6,2,5,4,8,3,7]
// Output: 49
// Explanation: The above vertical lines are represented by array [1,8,6,2,5,4,8,3,7]. In this case, the max area of water (blue section) the container can contain is 49.
// Example 2:

// Input: height = [1,1]
// Output: 1