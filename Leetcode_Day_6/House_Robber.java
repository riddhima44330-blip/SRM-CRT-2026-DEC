//using Recursion
class Solution {
    public int rob(int[] nums) {
        
        return solve(nums,0);
    }
    public int solve(int[] nums, int index) {
        if(index>=nums.length){
            return 0;
        }
        int pick=nums[index]+solve(nums,index+2);
        int notpick=solve(nums,index+1);

    return Math.max(pick, notpick);
}
}

    
        
    

    
