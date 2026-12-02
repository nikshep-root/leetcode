class Solution {
    public boolean isPalindromic(String s) {
        StringBuilder sb = new StringBuilder();
        for(int i =0;i<s.length();i++){
            int ascii = (int) s.charAt(i);
            String binary = Integer.toBinaryString(0x100 | ascii).substring(1);
            sb.append(binary);
        }
        String s2 = sb.toString();
        String s1 = sb.reverse().toString();
        return s1.equals(s2);
    }
}