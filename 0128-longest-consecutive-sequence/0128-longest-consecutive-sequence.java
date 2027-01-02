class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for(int n : nums){
            set.add(n);
        }
        int maxLong = 0;
        for(int n : set){
            if(!set.contains(n - 1)){
                int count = 1;
                int curr = n;
                while(set.contains(curr + 1)){
                    count++;
                    curr++;
                }
                maxLong = Math.max(count,maxLong);
            }
            if(maxLong > (set.size()/2)){
                return maxLong;
            }
        }
        return maxLong;
    }
}