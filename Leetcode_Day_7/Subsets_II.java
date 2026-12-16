class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {

        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> sublist = new ArrayList<>();

        Arrays.sort(nums);

        subsetfunc(nums, ans, 0, sublist);

        return ans;
    }

    public void subsetfunc(int[] nums, List<List<Integer>> ans, int idx, List<Integer> sublist) {

        ans.add(new ArrayList<>(sublist));

        for (int i = idx; i < nums.length; i++) {

            // Skip duplicate elements
            if (i > idx && nums[i] == nums[i - 1]) {
                continue;
            }

            sublist.add(nums[i]);

            subsetfunc(nums, ans, i + 1, sublist);

            sublist.remove(sublist.size() - 1);
        }
    }
}
