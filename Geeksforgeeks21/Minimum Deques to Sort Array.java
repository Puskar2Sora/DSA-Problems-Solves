import java.util.*;

class Solution {
    public int minDeques(int[] arr) {
        int n = arr.length;
        int[][] pairs = new int[n][2];
        for (int i = 0; i < n; i++) {
            pairs[i][0] = arr[i];
            pairs[i][1] = i;
        }
        Arrays.sort(pairs, Comparator.comparingInt(a -> a[0]));

        int deques = 1;
        boolean goingDown = true;

        for (int i = 1; i < n; i++) {
            int prevPos = pairs[i - 1][1];
            int currPos = pairs[i][1];

            if (currPos < prevPos) {
                if (!goingDown) {
                    deques++;
                    goingDown = true;
                }
            } else {
                goingDown = false;
            }
        }

        return deques;
    }
}
