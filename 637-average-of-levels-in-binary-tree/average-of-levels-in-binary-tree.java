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
    public List<Double> averageOfLevels(TreeNode root) {
        List<Double> arr=new ArrayList<>();
        Queue<TreeNode> queue=new LinkedList<>();
        queue.offer(root);
        while(!queue.isEmpty()){
            double avg=0;
            double sum=0;
            int n=queue.size();
            for(int i=0;i<n;i++){
                TreeNode node=queue.poll();
                sum+=node.val;

            
            
            if(node.left!=null){
            queue.offer(node.left);
            }
            if(node.right!=null){
            queue.offer(node.right);
            }
            }
            avg=sum/n;
            arr.add(avg);
        }return arr;
    }
}