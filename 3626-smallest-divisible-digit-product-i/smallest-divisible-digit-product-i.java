class Solution {
    public int smallestNumber(int n, int t) {
        for(int i =n;i<=n+10;i++){
            int digitProd = digitProd(i);
            if(digitProd % t == 0){
                return i;
            }
        }
        return -1;
    }
    private int digitProd(int n){
        int prod = 1;
        while(n != 0){
            int digit = n%10;
            prod *= digit;
            n = n/10;
        }
        return prod;
    }
}