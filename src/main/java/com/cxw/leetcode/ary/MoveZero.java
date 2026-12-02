package com.cxw.leetcode.ary;

public class MoveZero {
    public void moveZeroes(int[] nums) {
        if (nums == null || nums.length == 0) {
            return;
        }
        int right = nums.length - 1;
        int left = 0;
        while (left < right){
            if (nums[left] == 0 && nums[right] != 0) {
                move(nums, left, right);
                right--;
            }else if(nums[left] == 0){
                right--;
            }else{
                left++;
            }
        }
    }

    public void move(int[] ary, int i, int j) {
        for (int k = i; k < j; k++) {
            ary[k] = ary[k + 1];
        }
        ary[j] = 0;
    }

    public static void main(String[] args) {
        MoveZero moveZero = new MoveZero();
        int[] nums = {0,0,1};
        moveZero.moveZeroes(nums);
        for (int num : nums) {
            System.out.println(num);
        }
    }
}
