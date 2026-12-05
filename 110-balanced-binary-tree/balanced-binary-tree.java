/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    int max=0;
    public boolean isBalanced(TreeNode root) {
        return height(root)!=-1;
        
    }
    public int height(TreeNode root){
        if(root==null){
            return 0 ;
        }
        int n=height(root.left);
        int m=height(root.right);
        if(n==-1 || m==-1){
            return -1;
        }
        if(Math.abs(n-m)>1){
            return -1;
        }
        return 1+Math.max(m,n);

    }
}