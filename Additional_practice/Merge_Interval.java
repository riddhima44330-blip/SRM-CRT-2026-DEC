class Solution {
    public int[][] merge(int[][] intervals) {
//Sort intervals
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);

        List<int[]> list = new ArrayList<>();

        for (int i = 0; i < intervals.length; i++) {
//This checks whether the previous interval ends before the current interval starts.
//If true → No overlap, add the interval.
//If false → Overlap, merge them.
            if (list.isEmpty() || list.get(list.size()-1)[1] < intervals[i][0]) {
                list.add(intervals[i]);
            }
            else {
                //take the maximum ending
                list.get(list.size()-1)[1] =
                Math.max(list.get(list.size()-1)[1], intervals[i][1]);
            }
        }

        return list.toArray(new int[list.size()][]);
    }
}
