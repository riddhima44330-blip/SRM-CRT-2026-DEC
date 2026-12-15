//Using Recursion
class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int n=cost.length;
        return Math.min(step(cost,n-1),step(cost,n-2));
    }
    public int step(int [] cost,int n){
        if(n<0){
            return 0;
        }
        if(n==0||n==1){
            return cost[n];
        }
        return cost[n]+Math.min(step(cost,n-1),step(cost,n-2));

    }
}
