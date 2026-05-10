//1594. Maximum Non Negative Product in a Matrix
package Medium;
import java.util.*;
public class Maximum_Non_Negative_Product_in_a_Matrix{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int m=sc.nextInt();
        int n=sc.nextInt();
        int[][] mat=new int[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                mat[i][j]=sc.nextInt();
            }
        }int mod=1000000007;
        long[][] max=new long[m][n];
        long[][] min=new long[m][n];
        max[0][0]=mat[0][0];
        min[0][0]=mat[0][0];
        for(int j=1;j<n;j++){
            max[0][j]=max[0][j-1]*mat[j][0];
            min[0][j]=min[0][j-1]*mat[j][0];
        }
        for(int i=1;i<m;i++){
            max[i][0]=max[i-1][0]*mat[i][0];
            min[i][0]=min[i-1][0]*mat[i][0];
        }
        for(int i=1;i<m;i++){
            for(int j=1;j<n;j++){
                long a=max[i-1][j]*mat[i][j];
                long b=min[i-1][j]*mat[i][j];
                long c=max[i][j-1]*mat[i][j];
                long d=min[i][j-1]*mat[i][j];
                max[i][j]=Math.max(Math.max(a,b),Math.max(c,d));
                min[i][j]=Math.min(Math.min(a,b),Math.min(c,d));

            }

        }long ans=max[m-1][n-1];
        if(ans<0){
            System.out.print(-1);
        }int e=(int)(ans % mod);
        System.out.print(e);
        sc.close();

    }

}

// Input: grid = [[-1,-2,-3],[-2,-3,-3],[-3,-3,-2]]
// Output: -1
// Explanation: It is not possible to get non-negative product in the path from (0, 0) to (2, 2), so return -1.
// Example 2:


// Input: grid = [[1,-2,1],[1,-2,1],[3,-4,1]]
// Output: 8
// Explanation: Maximum non-negative product is shown (1 * 1 * -2 * -4 * 1 = 8).
// Example 3:


// Input: grid = [[1,3],[0,-4]]
// Output: 0
// Explanation: Maximum non-negative product is shown (1 * 0 * -4 = 0).
 