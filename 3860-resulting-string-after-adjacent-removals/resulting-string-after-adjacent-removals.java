class Solution {
    public String resultingString(String s) {
        Stack<Character> stack = new Stack<>();
        for(int i =0;i<s.length();i++){
            if(stack.isEmpty()) stack.push(s.charAt(i));
            else if((int)stack.peek() == (int)s.charAt(i)-1 || (int)stack.peek()-1 == (int)s.charAt(i) || (stack.peek() == 'a' && s.charAt(i) == 'z') || (stack.peek() == 'z' && s.charAt(i) == 'a')){
                stack.pop();
            } 
            else{
                stack.push(s.charAt(i));
            } 
        }
        StringBuilder sb = new StringBuilder();
        if(stack.isEmpty()) return sb.toString();
        while(!stack.isEmpty()){
            sb.append(stack.pop());
        }
        return sb.reverse().toString();
    }
}