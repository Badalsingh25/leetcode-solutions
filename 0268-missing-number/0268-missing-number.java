class Solution {
    public int missingNumber(int[] nums) {

        int totalSum = 0, arraySum = 0;
        int n = nums.length;
        totalSum = n * (n + 1) / 2;

        for (int val : nums) {
            arraySum += val;
        }
        return totalSum - arraySum;
    }
}