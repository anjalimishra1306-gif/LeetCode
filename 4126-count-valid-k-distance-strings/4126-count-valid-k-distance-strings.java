class Solution {
    static final long MOD = 1000000007;
    public int countValidStrings(int n, int k) {
       long ans = 1;

        for(int i = 0; i < k; i++){
            ans = (ans*26)% MOD;
        }
        for(int i = 0; i < n-k; i++){
            ans = (ans * 25) % MOD;
        }
        return(int) ans;
    }
}