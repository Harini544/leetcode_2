package Easy;
import java.util.*;
public class Longest_Common_Prefix {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        String[] strs=new String[n];
        for(int i=0;i<n;i++){
            strs[i]=sc.next();
        }
        String prefix=strs[0];
        for(int i=1;i<strs.length;i++){
            while(strs[i].indexOf(prefix)!=0){
                prefix=prefix.substring(0,prefix.length()-1);
            }
        }System.out.print("The longest common prefix : "+prefix);
        sc.close();
    }
}
// 3
// flower flow flight
// The longest common prefix : fl
// Example 1:

// Input: strs = ["flower","flow","flight"]
// Output: "fl"
// Example 2:

// Input: strs = ["dog","racecar","car"]
// Output: ""
// Explanation: There is no common prefix among the input strings.