package com.cxw.leetcodecourse.recursion.range;

/**
 * @author chengxuwei
 * @date 2021-04-15 09:59
 * @description 选牌问题
 * 给定一个整型数组arr，代表数值不同的纸牌排成一条线,
 * 玩家A和玩家B依次拿走每张纸牌,
 * 规定玩家A先拿，玩家B后拿,
 * 但是每个玩家每次只能拿走最左或最右的纸牌,
 * 玩家A和玩家B都绝顶聪明。请返回最后获胜者的分数。
 */
public class ChooseCardQuestion {
    public static void main(String[] args) {
        int[] arr = {1,3,12,4};
        int winScore = process(arr);
        System.out.println(winScore);
    }

    private static int process(int[] arr) {
        if(arr==null||arr.length==0){
            return 0;
        }
        return Math.max(first(arr,0,arr.length-1),second(arr,0,arr.length-1));
    }
//
    private static int first(int[] ary,int left,int right){
        //base case
        if(left == right){
            return ary[left];
        }
        return Math.max(ary[left]+second(ary,left+1,right),ary[right]+second(ary,left,right-1));
    }

    private static int second(int[] ary,int left,int right){
        //base case
        if(left == right){
            return 0;
        }
        return Math.min(first(ary,left+1,right),first(ary,left,right-1));
    }
}