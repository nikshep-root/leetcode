class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long SuffixSum=0;
        long PrefixSum=0;
        for(int num:nums){
            SuffixSum+=num;
        }
        int ind=0;
        long minAvg=Long.MAX_VALUE;
        for(int i=0;i<n-1;i++){
            PrefixSum+=nums[i];
            SuffixSum-=nums[i];
            long preAvg=PrefixSum/(i+1);
            long sufAvg=SuffixSum/(n-1-i);
            long diff=Math.abs(preAvg-sufAvg);
            if(diff<minAvg){
                ind=i;
                minAvg=diff;
            }
        }
        long lastAvg=(PrefixSum+SuffixSum)/n;
        if(Math.abs(lastAvg)<minAvg) ind=n-1;
        return ind;
    }
}