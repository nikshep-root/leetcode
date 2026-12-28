class Solution {
    public long findPermutationDifference(String s, String t) {
        HashMap<Character,List<Integer>> map1 = new HashMap<>();
        HashMap<Character,List<Integer>> map2 = new HashMap<>();
        for(int i =0;i<s.length();i++){
            char ch = s.charAt(i);
            if(!map1.containsKey(ch)){
                map1.put(ch,new ArrayList<>());
            }
            map1.get(ch).add(i);
        }
        for(int i =0;i<t.length();i++){
            char ch = t.charAt(i);
            if(!map2.containsKey(ch)){
                map2.put(ch,new ArrayList<>());
            }
            map2.get(ch).add(i);
        }
        long total = 0;
        for(int i=0;i<26;i++){
            char ch = (char)((int)('a')+i);
            if(!map1.containsKey(ch))continue;
            int n = map1.get(ch).size();
            List<Integer>l1 = map1.get(ch);
            List<Integer>l2 = map2.get(ch);

            for(int j=0;j<n;j++){
                total+=Math.abs(l1.get(j)-l2.get(j));
            }
        }

        return total;
    }
}