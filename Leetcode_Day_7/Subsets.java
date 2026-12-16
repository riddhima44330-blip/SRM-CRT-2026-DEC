//recursion in tree
class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        //main func includes all the defined data structures
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> sublist = new ArrayList<>();

        subsetfunc(nums, ans, 0, sublist);

        return ans;
    }

    public void subsetfunc(int[] nums, List<List<Integer>> ans, int idx, List<Integer> sublist) {
        //adding sublist into the ans list
        ans.add(new ArrayList<>(sublist));

        for (int i = idx; i < nums.length; i++) {
            //adding the curr data into the sublist
            sublist.add(nums[i]);
            //calling recursive call for the complete array

            subsetfunc(nums, ans, i + 1, sublist);
            //backtracking removing the last data and move to the next

            sublist.remove(sublist.size() - 1);
        }
    }
}
