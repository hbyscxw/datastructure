package com.cxw.leetcodecourse.recursion.lefttoright;

/**
 * @author chengxuwei
 * @date 2021-04-14 10:39
 * @description 背包问题
 *  从左往右尝试
 */
public class BagQuestion {
    public static void main(String[] args) {
        //重量
        int[] w = {};
        //价值
        int[] v = {};
        int bag = 10;
        int r = process(w,v,0,0,bag);
        System.out.println(r);
    }

    private static int process(int[] w, int[] v, int index, int alreadyW, int bag) {
        if(alreadyW>bag){
            return -1;
        }
        if(index== w.length){
            return 0;
        }
        //不用当前重量物品
        int p1 = process(w,v,index+1,alreadyW,bag);
        int p2 = -1;
        int p2next = process(w,v,index+1,alreadyW+w[index],bag);
        if(p2next!=-1){
            p2 = v[index]+p2next;
        }
        return Math.max(p1,p2);
    }

    private static int process(int[] w, int[] v, int index, int remainW) {
        if(remainW<0){
            return -1;
        }
        if(index==w.length){
            return 0;
        }
        //不用当前物品
        int p1 = process(w,v,index+1,remainW);
        int p2 = -1;
        int p2next = process(w,v,index+1,remainW-w[index]);
        if(p2next!=-1){
            p2 = p2next+v[index];
        }
        return Math.max(p1,p2);
    }
}