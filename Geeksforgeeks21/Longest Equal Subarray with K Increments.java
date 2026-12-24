import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public int longestEqualK(int[] arr, int k) {
        int n = arr.length;
        long[] pref = new long[n + 1];
        for (int i = 0; i < n; i++)
            pref[i + 1] = pref[i] + arr[i];
        Deque<Integer> dq = new ArrayDeque<>(); 
        int l = 0, ans = 0;
        for (int r = 0; r < n; r++) {
            while (!dq.isEmpty() && arr[dq.peekLast()] <= arr[r])
                dq.pollLast();
            dq.offerLast(r);
            while (l <= r) {
                long maxVal = arr[dq.peekFirst()];
                long len = r - l + 1;
                long cost = maxVal * len - (pref[r + 1] - pref[l]);
                if (cost <= k) break;
                l++;
                if (!dq.isEmpty() && dq.peekFirst() < l) {
                    dq.pollFirst();
                }
            }
            ans = Math.max(ans, r - l + 1);
        }

        return ans;
    }
}
