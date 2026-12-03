class Solution {
    public int missingNumber(int[] nums) {
        int actualSum = 0;
        int arraySum = 0;
        int i = 0;
        for(i=0;i<nums.length;i++){
            actualSum += i;
            arraySum += nums[i];
        }
        actualSum += i;
        return actualSum - arraySum;
    }
}
