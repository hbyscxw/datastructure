package com.cxw.leetcode.tree;

import java.util.LinkedList;
import java.util.Queue;

public class TreeUtils {
    /**
     * leetcode 层序遍历数组转二叉树，null 表示空节点
     * 例如 {1,2,3,null,4} 得到 1 的左子 2、右子 3，2 的右子为 4
     */
    public static TreeNode aryToTree(Integer[] ary){
        if(ary==null||ary.length==0||ary[0]==null){
            return null;
        }
        TreeNode root = new TreeNode(ary[0]);
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        int i = 1;
        while (i < ary.length && !queue.isEmpty()) {
            TreeNode cur = queue.poll();
            // 先构造左子节点
            if (i < ary.length && ary[i] != null) {
                cur.left = new TreeNode(ary[i]);
                queue.offer(cur.left);
            }
            i++;
            // 再构造右子节点
            if (i < ary.length && ary[i] != null) {
                cur.right = new TreeNode(ary[i]);
                queue.offer(cur.right);
            }
            i++;
        }
        return root;
    }

    public static void main(String[] args) {
        Integer[] ary = {2,null,3,null,4,null,5,null,6};
        TreeNode root = aryToTree(ary);
        System.out.println(root);
    }
}
