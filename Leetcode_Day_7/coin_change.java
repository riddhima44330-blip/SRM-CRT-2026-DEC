//using recursion
class Solution {
    public int coinChange(int[] coins, int amount) {
        int ans = solve(coins, amount);

        if(ans == Integer.MAX_VALUE) {
            return -1;
        }

        return ans;
    }

    public int solve(int[] coins, int amount) {

        if(amount == 0) {
            return 0;
        }

        if(amount < 0) {
            return Integer.MAX_VALUE;
        }

        int min = Integer.MAX_VALUE;

        for(int i = 0; i < coins.length; i++) {

            int res = solve(coins, amount - coins[i]);

            if(res != Integer.MAX_VALUE) {
                min = Math.min(min, res + 1);
            }
        }

        return min;
    }
}
