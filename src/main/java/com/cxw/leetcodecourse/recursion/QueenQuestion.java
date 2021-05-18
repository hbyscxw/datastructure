package com.cxw.leetcodecourse.recursion;

/**
 * @author chengxuwei
 * @date 2021-04-19 17:49
 * @description 皇后放棋盘问题
 */
public class QueenQuestion {
    public static void main(String[] args) {
        int n = 4;
        int res = putQueen(n);
        System.out.println(res);
    }

    private static int putQueen(int n) {
        int[] record = new int[n];
        return process(record,0,n);
    }

    private static int process(int[] record, int i, int n) {
        if(i==n){
            return 1;
        }
        int res = 0;
        for (int j = 0; j < n; j++) {
            if(valid(record,i,j)){
                record[i] = j;
                res += process(record,i+1,n);
            }
        }
        return res;
    }

    private static boolean valid(int[] record, int i, int j) {
        for (int k = 0; k < i; k++) {
            if(record[k]==j||Math.abs(record[k]-i)==Math.abs(record[k]-j)){
                return false;
            }
        }
        return true;
    }
}