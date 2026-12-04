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
    List<List<Integer>> ans = new ArrayList<>();
    public List<List<Integer>> levelOrder(TreeNode root) {
        if(root==null) return ans;
        Queue<TreeNode> qu = new LinkedList<>();
        qu.add(root);

        while(!qu.isEmpty()){
            List<Integer> ll = new ArrayList<>();
            int size = qu.size();
            for(int i= 0;i<size;i++){
                TreeNode curr = qu.poll();
                ll.add(curr.val);
                if(curr.left != null){
                    qu.add(curr.left);
                }
                if(curr.right !=null){
                    qu.add(curr.right);
                }
            }
            ans.add(ll);
        }
        return ans;
        
    }
}