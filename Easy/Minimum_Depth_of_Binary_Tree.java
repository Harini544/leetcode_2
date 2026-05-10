//111. Minimum Depth of Binary Tree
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
public class Minimum_Depth_of_Binary_Tree {
    public static tree bintree(int[] arr){
        if(arr.length==0) return null;
        tree root=new tree(arr[0]);
        Queue<tree>queue=new LinkedList<>();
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
        }return root;
    }
    public static int mindep(tree root){
        if(root==null) return 0;
        Queue<tree>queue=new LinkedList<>();
        queue.add(root);
        int d=1;
        while(!queue.isEmpty()){
            int size=queue.size();
            for(int i=0;i<size;i++){
                tree cur=queue.poll();
                if(cur.left==null && cur.right==null){
                    return d;
                }
                if(cur.left!=null){
                    queue.add(cur.left);
                }
                if(cur.right!=null){
                    queue.add(cur.right);
                }
            }d++;
            
        }return d;

    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        tree root=bintree(arr);
        int res=mindep(root);
        System.out.print(" Minimum depth of the tree is : "+res);
        sc.close();

    }
}
// 7
// 3 9 20 -1 -1 15 7
//  Minimum depth of the tree is : 2
// Input: root = [3,9,20,null,null,15,7]
// Output: 2
// Example 2:

// Input: root = [2,null,3,null,4,null,5,null,6]
// Output: 5
 