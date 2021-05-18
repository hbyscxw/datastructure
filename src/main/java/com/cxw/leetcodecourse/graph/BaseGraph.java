package com.cxw.leetcodecourse.graph;

import java.util.*;

/**
 * @author chengxuwei
 * @date 2021-03-18 14:50
 * @description 图的深度遍历、广度遍历
 */
public class BaseGraph {

    //深度优先遍历
    public void dfs(Node node){
        Stack<Node> stack = new Stack<>();
        Set<Node> set = new HashSet<>();
        set.add(node);
        stack.add(node);
        System.out.println(node.value);
        while(!stack.isEmpty()){
            Node n = stack.pop();
            List<Node> nexts = n.nexts;
            for (Node next : nexts) {
                if (!set.contains(next)) {
                    stack.add(n);//当前也得放进去
                    set.add(next);
                    stack.add(next);
                    System.out.println(next.value);
                    break;
                }
            }
        }
    }
    //广度优先遍历
    public void bfs(Node node){
        Queue<Node> queue = new LinkedList<>();
        Set<Node> set = new HashSet<>();
        set.add(node);
        queue.add(node);
        while(!queue.isEmpty()){
            Node n = queue.poll();
            System.out.println(node.value);
            List<Node> nexts = n.nexts;
            for (Node next : nexts) {
                if(!set.contains(next)){
                    set.add(next);
                    queue.add(next);
                }
            }
        }
    }
}
class Node{
    public int value;
    public List<Node> nexts;

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        Node node = (Node) o;

        return value == node.value;

    }

    @Override
    public int hashCode() {
        return value;
    }
}