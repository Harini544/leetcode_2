// 94. Binary Tree Inorder Traversal
//145. Binary Tree Postorder Traversal
//144. Binary Tree Preorder Traversal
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
public class Binary_Tree_Inorder_Traversal {
    public tree inorder(int arr[]){
        if(arr.length==0) return null;
        tree root=new tree(arr[0]);
        Queue<tree> queue=new LinkedList<>();
        queue.add(root);
        int i=1;
        while(!queue.isEmpty() &&i<arr.length){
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

    }
    public void inorderdisplay(tree root,List<Integer> res){
        if(root==null) return;
        inorderdisplay(root.left,res);
        res.add(root.val);
        inorderdisplay(root.right,res);
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        Binary_Tree_Inorder_Traversal bt=new Binary_Tree_Inorder_Traversal();
        tree tr=bt.inorder(arr);
        List<Integer> res=new ArrayList<>();
        bt.inorderdisplay(tr,res);
        System.out.print("The inorder : "+res);
        sc.close();
    }
    
}

// 3
// 1 2 3
// The inorder : [2, 1, 3]


// public void preorderdisplay(tree root,List<Integer> res){
//         if(root==null) return;
//         res.add(root.val);
//         preorderdisplay(root.left,res);
//         preorderdisplay(root.right,res);
//     }
//}
// public void postorderdisplay(tree root,List<Integer> res){
//         if(root==null) return;
//         postorderdisplay(root.left,res);
//         postorderdisplay(root.right,res);
//         res.add(root.val);
//     }
// }
//=========================================================================================================================
// //Binary Tree Postorder Traversal
// Example 1:

// Input: root = [1,null,2,3]

// Output: [3,2,1]

// Explanation:



// Example 2:

// Input: root = [1,2,3,4,5,null,8,null,null,6,7,9]

// Output: [4,6,7,5,2,9,8,3,1]

// Explanation:



// Example 3:

// Input: root = []

// Output: []

// Example 4:

// Input: root = [1]

// Output: [1]
//===============================================================================================================================
//144. Binary Tree Preorder Traversal
// Example 1:

// Input: root = [1,null,2,3]

// Output: [1,2,3]

// Explanation:



// Example 2:

// Input: root = [1,2,3,4,5,null,8,null,null,6,7,9]

// Output: [1,2,4,5,6,7,3,8,9]

// Explanation:



// Example 3:

// Input: root = []

// Output: []

// Example 4:

// Input: root = [1]

// Output: [1]
//===============================================================================================================================
//94. Binary Tree Inorder Traversal
// Example 1:   
// Input: root = [1,null,2,3]

// Output: [1,3,2]

// Explanation:



// Example 2:

// Input: root = [1,2,3,4,5,null,8,null,null,6,7,9]

// Output: [4,2,6,5,7,1,3,9,8]

// Explanation:



// Example 3:

// Input: root = []

// Output: []

// Example 4:

// Input: root = [1]

// Output: [1]



