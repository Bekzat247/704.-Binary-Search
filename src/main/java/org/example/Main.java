package org.example;

public class Main {
    static class Solution {
        public int search(int[] nums, int target) {
            int left = 0;
            int right = nums.length - 1;

            while(left <= right){
                int middle = left + (right - left) / 2;
                if(nums[middle] == target){
                    return middle;
                }else if(nums[middle] > target ){
                    right = middle-1;
                }
                else if(nums[middle] < target){
                    left = middle +1;
                }
            }
            return -1;
        }
    }
    static void main() {
        Solution solution = new Solution();

        System.out.println(solution.search(
                new int[]{-1, 0, 3, 5, 9, 12}, 9));

        System.out.println(solution.search(
                new int[]{-1, 0, 3, 5, 9, 12}, 2));

        System.out.println(solution.search(
                new int[]{1, 2, 3, 4, 5}, 1));

        System.out.println(solution.search(
                new int[]{1, 2, 3, 4, 5}, 5));

        System.out.println(solution.search(
                new int[]{7}, 7));

        System.out.println(solution.search(
                new int[]{1, 3}, 3));

        System.out.println(solution.search(
                new int[]{}, 5));

        System.out.println(solution.search(
                new int[]{-10, -8, -5, -2, 0}, -5));

        System.out.println(solution.search(
                new int[]{1, 2, 3, 4}, 10));

        System.out.println(solution.search(
                new int[]{1, 2, 3, 4}, -5));
    }

}
