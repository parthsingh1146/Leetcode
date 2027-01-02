class Solution {
    public int secondHighest(String s) {
        char[] sArr = s.toCharArray();
        int max = -1;
        int secMax = -1;
        for(char c : sArr){
            int num = c - '0';
            if(num >= 0 && num <= 9){
                if(num > max){
                    secMax = max;
                    max = num;
                }
                else if(num > secMax && num < max){
                    secMax = num;
                }
            }
        }
        return secMax;
    }
}