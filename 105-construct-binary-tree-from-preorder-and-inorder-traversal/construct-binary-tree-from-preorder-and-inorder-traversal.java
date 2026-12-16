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
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<inorder.length;i++)
        {
            map.put(inorder[i],i);
        }
        TreeNode root=buildtree(preorder,0,preorder.length-1,inorder,0,inorder.length-1,map);
        return root;
    }
    public TreeNode buildtree(int[] preorder,int prestart,int prend,int[] inorder,int instart,int inend,HashMap<Integer,Integer> map)
    {
         if(prestart>prend || instart>inend)return null;

         TreeNode root=new TreeNode(preorder[prestart]);
         int inRoot=map.get(root.val);
         int numsleft=inRoot-instart;
         root.left=buildtree(preorder,prestart+1,prestart+numsleft,inorder,instart,inRoot-1,map);
         root.right=buildtree(preorder,prestart+numsleft+1,prend,inorder,inRoot+1,inend,map);

         return root;
    }
}