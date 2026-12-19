class Solution {
    public int countSubarrays(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        int ans = 0;
        for(int i =0;i<nums.length;i++){
            if(set.contains(nums[i])) ans++;
            set.add(nums[i]);
        }
        return ans;
    }
}