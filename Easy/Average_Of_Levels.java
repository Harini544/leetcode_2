//637. Average of Levels in Binary Tree
package Easy;
import java.util.*;
class tree{
    int val;
    tree left;
    tree right;
    public tree(int val){
        this.val=val;
        left=null;
        right=null;
    }
}
public class Average_Of_Levels {
    public static tree bintree(int[] arr){
        if(arr.length==0) return null;
        tree root =new tree(arr[0]);
        Queue<tree> queue=new LinkedList<>();
        queue.add(root);
        int i=1;
        while(!queue.isEmpty() && i<arr.length){
            tree cur=queue.poll();
            if(arr[i]!=-1){
                cur.left=new tree(arr[i]);
                queue.add(cur.left);
            }i++;
            if(i<arr.length && arr[i]!=-1){
                cur.right=new tree(arr[i]);
                queue.add(cur.right);
            }i++;
        }
        return root;
    }public static List<Double> avg(tree root){
        List<Double> res=new ArrayList<>();
        Queue<tree> queue=new LinkedList<>();
        queue.add(root);
        while(!queue.isEmpty()){
            int size=queue.size();
            double sum=0;
            for(int i=0;i<size;i++){
                tree cur=queue.poll();
                sum+=cur.val;
                if(cur.left!=null){
                    queue.add(cur.left);
                }
                if(cur.right!=null){
                    queue.add(cur.right);
                }
            }
            res.add(sum/size);
        }return res;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        tree root= bintree(arr);
        List<Double> res=avg(root);
        System.out.print("The Average of each levels : "+res);
        sc.close();
    }
    
}

// 7
// 3 8 9 -1 -1 15 18     
// The Average of each levels : [3.0, 8.5, 16.5]

// Input: root = [3,9,20,null,null,15,7]
// Output: [3.00000,14.50000,11.00000]
// Explanation: The average value of nodes on level 0 is 3, on level 1 is 14.5, and on level 2 is 11.
// Hence return [3, 14.5, 11].
// Example 2:


// Input: root = [3,9,20,15,7]
// Output: [3.00000,14.50000,11.00000]