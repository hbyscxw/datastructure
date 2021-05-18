package com.cxw.leetcodecourse.recursion;

/**
 * @author chengxuwei
 * @date 2021-04-22 16:20
 * @description 机器行走问题
 *
 * 假设有排成一行的N个位置，记为1~N，N一定大于或等于2
 * 开始时机器人在其中的M位置上(M - -定是1~N中的一个)
 * 如果机器人来到1位置，那么下一步只能往右来到2位置;
 * 如果机器人来到N位置，那么下一步只能往左来到N-1位置;
 * 如果机器人来到中间位置，那么下一步可以往左走或者往右走;
 * 规定机器人必须走K步，最终能来到P位置(P也是1 ~N中的一个)的方法有多少种
 * 给定四个参数N、M、K、P，返回方法数。
 */
public class MachineWalk {
    public static void main(String[] args) {
        int n = 6;
        int m = 1;
        int k = 1;
        int p = 2;
        int res = walk(n,m,k,p);
        System.out.println(res);
    }


    private static int walk(int n, int m, int k, int p) {
        if(n<2||m<1||k<1||p<1||m>n||p>n){
            return 0;
        }
        return doWalk(n,m,k,p);
    }
    /**
     *
     * @param n 个位置
     * @param cur 当前机器人位置
     * @param rem 剩余步数
     * @param p 目标点
     * @return
     */
    private static int doWalk(int n, int cur, int rem, int p) {
        if(rem==0){
            return cur==p?1:0;
        }
        //只能向右走
        if(cur==1){
            return doWalk(n,cur+1,rem-1,p);
        }
        //只能向左走
        if(cur==n){
            return doWalk(n,cur-1,rem-1,p);
        }
        //向右走+向左走
        return doWalk(n,cur+1,rem-1,p) + doWalk(n,cur-1,rem-1,p);
    }

}