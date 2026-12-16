class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        backtrack(candidates, target, 0, new ArrayList<>(), ans);
        return ans;
    }

    private void backtrack(int[] candidates, int remaining, int idx,
                           List<Integer> current, List<List<Integer>> ans) {
        if (remaining == 0) {
            ans.add(new ArrayList<>(current));
            return;
        }

        for (int i = idx; i < candidates.length; i++) {
            if (candidates[i] > remaining) {
                continue;
            }

            current.add(candidates[i]);
            // Use i again because each candidate may be chosen repeatedly.
            backtrack(candidates, remaining - candidates[i], i, current, ans);
            current.remove(current.size() - 1);
        }
    }
}
