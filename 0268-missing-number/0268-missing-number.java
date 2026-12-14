class Solution {
    public int missingNumber(int[] nums) {

        int arraySum = 0;
        int n = nums.length;
        int totalSum = n * (n + 1) / 2;

        for (int val : nums) {
            arraySum += val;
        }
        return totalSum - arraySum;
    }
}