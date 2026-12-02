package com.cxw.leetcode.tree;

/**
 * 111. 二叉树的最小深度
 *
 */
public class MinDepthTree {

    public static void main(String[] args) {
        Integer[] ary = {2,null,3,null,4,null,5,null,6};
        TreeNode root = TreeUtils.aryToTree(ary);
        System.out.println(new MinDepthTree().minDepth(root));
    }
    public int minDepth(TreeNode root) {
        if(root == null){
            return 0;
        }
        if(root.left == null){
            return minDepth(root.right)+1;
        }
        if(root.right == null){
            return minDepth(root.left)+1;
        }
        return Math.min(minDepth(root.left),minDepth(root.right))+1;
    }
}
