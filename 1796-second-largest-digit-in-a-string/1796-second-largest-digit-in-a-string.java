class Solution {
    public int secondHighest(String s) {
        int n = s.length();
        int max = -1;
        int secMax = -1;
        for(int i = 0;i<n;i++){
            int num = s.charAt(i) - '0';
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