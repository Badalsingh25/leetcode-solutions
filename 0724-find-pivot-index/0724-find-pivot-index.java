class Solution {
    public int pivotIndex(int[] nums) {

        int sum = 0;
        for(int val : nums){
            sum += val;
        }
        int leftSum = 0;

        for(int i = 0; i < nums.length; i++){
            int rightSum = sum - leftSum - nums[i];

            if(leftSum == rightSum) return i;
            else leftSum += nums[i];
        }
        return -1;
    }
}