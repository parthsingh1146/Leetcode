class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>> map = new HashMap<>();
        for(String s : strs){
            char[] sArr = s.toCharArray();
            Arrays.sort(sArr);
            String sValue = String.valueOf(sArr);
            if(map.containsKey(sValue)){
                List<String> li = map.get(sValue);
                li.add(s);
                map.put(sValue,li);
            }
            else{
                List<String> li = new ArrayList<>();
                li.add(s);
                map.put(sValue,li);
            }
        }
        List<List<String>> ans = new ArrayList<>();
        for(String key : map.keySet()){
            ans.add(map.get(key));
        }
        return ans;
    }
}