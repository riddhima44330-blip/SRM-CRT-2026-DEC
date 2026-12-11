class Solution {
    public int missingNumber(int[] nums) {
        int actualsum=0;
        int expsum= nums.length * (nums.length+1)/2;
        for (int i=0;i<nums.length;i++){
            actualsum = actualsum+nums[i];
        }
        return expsum-actualsum;
    }
}
