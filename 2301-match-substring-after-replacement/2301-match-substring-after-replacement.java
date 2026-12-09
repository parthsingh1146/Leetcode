class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int end = sub.length() - 1;
        int start = 0;
        boolean[][] canReplace = new boolean[128][128];
        for (char[] map : mappings) {
            canReplace[map[0]][map[1]] = true;
        }
        while(end < s.length()){
            int minIndex = start;
            boolean correctWindow = true;
            for(int i = 0;i<sub.length();i++){
                char sChar = s.charAt(start + i);
                char subChar = sub.charAt(i);
                if (sChar != subChar && !canReplace[subChar][sChar]) {
                    correctWindow = false;
                    break;
                }
            }
            if(correctWindow){
                return true;
            }
            end++;
            start++;
        }
        return false;
    }
}