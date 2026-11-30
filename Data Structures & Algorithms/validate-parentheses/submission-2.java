
class Solution {
    public boolean isValid(String s) {
        java.util.Deque<Character> stack = new java.util.ArrayDeque<>();
        char[] chars = s.toCharArray();

        for(char c : chars){
            if(c == '(' || c == '{' || c == '['){
                stack.push(c);
            } else if(c == ')'){
                if(stack.isEmpty() || stack.peek() != '(') return false;
                stack.pop();
            } else if(c == '}'){
                if(stack.isEmpty() || stack.peek() != '{') return false;
                stack.pop();
            } else{
                if(stack.isEmpty() || stack.peek() != '[') return false;
                stack.pop();
            }
            
        }
        if(!stack.isEmpty()) return false;
        return true;
    }
}
