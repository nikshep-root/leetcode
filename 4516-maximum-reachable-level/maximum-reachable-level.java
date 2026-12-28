class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        int maxLevel = x;
        while(t >= 0){
            if(maxLevel == 100) return 100;
            if(maxLevel < 70){
                t -= fastRate;
                maxLevel++;
            }
            else{
                t -= slowRate;
                maxLevel++;
            }
        }
        return maxLevel-1;
    }
}