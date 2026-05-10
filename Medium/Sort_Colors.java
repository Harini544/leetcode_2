//75. Sort Colors
package Medium;
import java.util.*;
public class Sort_Colors {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int c0=0;
        int c1=0;
        int c2=0;
        for(int i=0;i<n;i++){
            if(arr[i]==0) c0++;
            if(arr[i]==1) c1++;
            if(arr[i]==2) c2++;
        }int ind=0;
        for(int i=0;i<c0;i++){
            arr[ind++]=0;
        }
        for(int i=0;i<c1;i++){
            arr[ind++]=1;
        }
        for(int i=0;i<c2;i++){
            arr[ind++]=2;
        }
        System.out.print(Arrays.toString(arr));
        sc.close();
    }
}

// 6
// 2 0 0 0 1 2   
// [0, 0, 0, 1, 2, 2]

// Example 1:

// Input: nums = [2,0,2,1,1,0]
// Output: [0,0,1,1,2,2]
// Example 2:

// Input: nums = [2,0,1]
// Output: [0,1,2]