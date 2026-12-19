class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int k =0;
        for(int i =0;i<words.length;i++){
            for(int j =0;j<words[i].length();j++){
                if(k == s.length() || words[i].charAt(j) != s.charAt(k)){
                    return false;
                }
                k++;
            }
            if(k==s.length()) return true;
        }
        return false;
    }
}