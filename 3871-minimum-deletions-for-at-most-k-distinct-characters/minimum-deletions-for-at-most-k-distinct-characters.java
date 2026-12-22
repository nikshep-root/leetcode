class Solution {
    public int minDeletion(String s, int k) {
        int freq[] = new int[26];
        for(int ch : s.toCharArray()){
            freq[ch-'a']++;
        }
        List<Integer> list = new ArrayList<>();
        for(int x : freq){
            if(x>0) list.add(x);
        }
        Collections.sort(list);
        int remove = Math.max(0,list.size()-k);
        int ans = 0;
        for(int i =0;i<remove;i++){
            ans+=list.get(i);
        }
        return ans;
    }
}