class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> list = new ArrayList<>();
        HashMap<Integer,Boolean> map = new HashMap<>();
        for(int i = 0;i<bulbs.size();i++){
            int bulb = bulbs.get(i);
            map.put(bulb,!map.getOrDefault(bulb, false));
        }
        for(int bulb : map.keySet()){
            if(map.get(bulb)){
                list.add(bulb);
            }
        }
        Collections.sort(list);
        return list;
    }
}