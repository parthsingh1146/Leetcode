class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for(int n : nums){
            set.add(n);
        }
        int maxLong = 0;
        HashSet<Integer> visited = new HashSet<>();
        for(int n : nums){
            if(!set.contains(n - 1) && !visited.contains(n)){
                int count = 1;
                int curr = n;
                while(set.contains(curr + 1)){
                    count++;
                    curr++;
                }
                if(count > maxLong){
                    maxLong = count;
                }
            }
            visited.add(n);
        }
        return maxLong;
    }
}