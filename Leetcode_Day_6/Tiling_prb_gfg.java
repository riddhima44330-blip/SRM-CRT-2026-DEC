class Solution {
    public int numberOfWays(int n) {
        // code here
        int m=2;
        if(n<m){
            return 1;
            
        }
        if(m==n){
            return 2;
        }
        return numberOfWays(n-1)+numberOfWays(n-2);
    }
};
