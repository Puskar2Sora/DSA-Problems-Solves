class Solution {
    public int[] pointCounts(int n, int[][] intervals) {
        int[] res = new int[n];
        for (int[] interval : intervals) {
            int l = interval[0];
            int r = interval[1];
            int count = interval[2];
            res[l] += count;
            if (r + 1 < n)
                res[r + 1] -= count;
        }
        for (int i = 1; i < n; i++) 
            res[i] += res[i - 1];
        return res;
    }
}
