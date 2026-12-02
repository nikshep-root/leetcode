class Solution {
    public String reversePrefix(String s, int k) {
        StringBuilder sb = new StringBuilder();
        String rev = s.substring(0, k);
        String rest = s.substring(k,s.length());
        sb.append(rev);
        sb.reverse();
        sb.append(rest);
        return sb.toString();
    }
}