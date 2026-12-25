class Solution {
    private static final long MOD = 1_000_000_007L;
    private long modPow(long base, long exp) {
        long res = 1;
        base %= MOD;
        while (exp > 0) {
            if ((exp & 1L) == 1L) res = (res * base) % MOD;
            base = (base * base) % MOD;
            exp >>= 1;
        }
        return res;
    }
    public int findNthTerm(int n, int[] arr) {
        int k = arr.length;
        if (n < k) {
            return (int) (((long) arr[n] % MOD + MOD) % MOD);
        }
        long[] window = new long[k];
        long prod = 1;
        for (int i = 0; i < k; i++) {
            long val = ((long) arr[i] % MOD + MOD) % MOD;
            if (val == 0) return 0; 
            window[i] = val;
            prod = (prod * val) % MOD;
        }
        long curr = prod;
        for (int i = k; i <= n; i++) {
            curr = prod;
            if (i == n) break;
            int idx = i % k;
            long oldest = window[idx];
            window[idx] = curr;
            long inv = modPow(oldest, MOD - 2);
            prod = (prod * inv) % MOD;
            prod = (prod * curr) % MOD;
        }
        return (int) curr;
    }
}
