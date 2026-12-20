class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int freq[] = new int[26];
        for(int i =0;i<word.length();i++){
            freq[word.charAt(i)-'a']++;
        }
        int sum = 0;
        for(int i =0;i<chars.length();i++){
            char ch = chars.charAt(i);
            int mayGet = Math.min(freq[ch-'a'],limits[i]);
            sum += mayGet;
        }
        return sum;
    }
}