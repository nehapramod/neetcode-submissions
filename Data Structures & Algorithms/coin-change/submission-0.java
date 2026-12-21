class Solution {
    public int coinChange(int[] coins, int amount) {
        int[] T = new int[amount+1];
        Arrays.fill(T, amount + 1);
        T[0] = 0;
        for(int b=1; b<amount+1; b++){
            for(int i=0; i<coins.length; i++){
                if(coins[i]<=b && T[b]> (1+T[b-coins[i]])){
                    T[b] = 1+T[b-coins[i]];
                }
            }
        }
        return T[amount] > amount? -1: T[amount];
    }
}
