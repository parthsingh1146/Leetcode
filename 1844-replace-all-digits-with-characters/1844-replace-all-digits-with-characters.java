class Solution {
    public String replaceDigits(String s) {
        char[] sArr = s.toCharArray();
        for(int i = 1;i<sArr.length;i+=2){
            sArr[i] = (char) (sArr[i-1] + (int)sArr[i] - '0');
        }
        return String.valueOf(sArr);
    }
}