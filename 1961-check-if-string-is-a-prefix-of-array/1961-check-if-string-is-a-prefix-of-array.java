class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int idx = 0;
        int i = 0;
        while(idx < s.length() && i < words.length){
            for(int j = 0;j<words[i].length();j++){
                if(idx >= s.length()) return false;
                if(words[i].charAt(j) != s.charAt(idx)) return false;
                idx++;
            }
            i++;
        }
        if(idx < s.length()) return false;
        return true;
    }
}