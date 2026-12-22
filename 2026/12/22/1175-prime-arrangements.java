// Practice | Easy | https://leetcode.com/problems/prime-arrangements/
class Solution {
    public int numPrimeArrangements(int n) {
        final int mod = 1_000_000_007;
        boolean[] composite = new boolean[n + 1];
        int primes = 0;
        for (int p = 2; p <= n; p++) {
            if (composite[p]) continue;
            primes++;
            for (int j = p * p; j <= n; j += p) {
                composite[j] = true;
            }
        }

        // Prime and non-prime positions can be permuted independently.
        long ways = 1;
        for (int i = 2; i <= primes; i++) ways = ways * i % mod;
        for (int i = 2; i <= n - primes; i++) ways = ways * i % mod;
        return (int) ways;
    }
}
