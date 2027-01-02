class Solution {
    public int secondHighest(String s) {
        int[] freq = new int[10];
        for(int i =0;i<s.length();i++){
            char ch = s.charAt(i);
            if(Character.isDigit(ch)){
                freq[ch - '0']++;
            }
        }
        boolean close = true;
        for(int i = 9;i>= 0;i--){
            if(freq[i] != 0){
                if(close){
                    close = false;
                }
                else{
                    return i;
                }
            }
        }
        return -1;
    }
}