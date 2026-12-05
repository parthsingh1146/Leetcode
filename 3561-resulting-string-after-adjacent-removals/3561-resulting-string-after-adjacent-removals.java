class Solution {
    public String resultingString(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        char[] chars = s.toCharArray();
        for(char c : chars){ 
            boolean deleted = false;
            if(!stack.isEmpty() && ((stack.peek() == 'z' && c == 'a' ) || ( stack.peek() == 'a' && c == 'z'))){
                deleted = true;
                stack.pop();
            }
            else if(!stack.isEmpty() && ( stack.peek() == c + 1 || stack.peek() == c - 1)){
                deleted = true;
                stack.pop();
            }
            if(!deleted)
            stack.push(c);
        }
        StringBuilder sb = new StringBuilder();
        while(!stack.isEmpty()){
            sb.append(stack.pollLast());
        }
        return sb.toString();
    }
}