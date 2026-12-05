class Solution {
    public String resultingString(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        char[] chars = s.toCharArray();
        for(char c : chars){ 
            int diff = 0;
            if(!stack.isEmpty()){
                diff = Math.abs(stack.peek() - c);
            }
            if(diff == 1 || diff == 25){
                stack.pop();
            }
            else
            stack.push(c);
        }
        StringBuilder sb = new StringBuilder();
        while(!stack.isEmpty()){
            sb.append(stack.pollLast());
        }
        return sb.toString();
    }
}