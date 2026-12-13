class Solution {
    public String replaceDigits(String s) {
        char[] sArr = s.toCharArray();
        for(int i = 1;i<sArr.length;i+=2){
            int curr = sArr[i] - '0';
            int prev = (int) sArr[i-1];
            sArr[i] = (char) (prev + curr);
        }
        return String.valueOf(sArr);
    }
}