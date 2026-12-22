class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> map = new HashMap<>();
        for(int i = 0;i<s.length();i++){
            char c = s.charAt(i);
            map.put(c , map.getOrDefault(c , 0)+1);
        }
        List<Integer> li = new ArrayList<>();
        for(int v : map.values()){
            li.add(v);
        }
        Collections.sort(li);
        int count = 0;
        for (int i = 0; i < li.size() - k; i++) {
            count += li.get(i);
        }
        return count;
    }
}