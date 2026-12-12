class Solution {
    public int countSpecialIntegers(int[] nums) {
        HashMap<Integer,List<Integer>> map = new HashMap<>();
        for(int i = 0;i<nums.length;i++){
            List<Integer> list;
            if(!map.containsKey(nums[i])){
                list = new ArrayList<>();
                list.add(i);
            }else{
                list = map.get(nums[i]);
                list.add(i);
            }
            map.put(nums[i] ,list);
        }
        int count = 0;
        for(List<Integer> li : map.values()){
            if(li.size() == 3)
                if(li.get(2) - li.get(1) == li.get(1) - li.get(0)) 
                    count++;
        }
        return count;
    }
}