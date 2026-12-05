class Solution {
    public String resultingString(String s) {
        Stack<Character> stack =  new Stack<>();
        for(int i=0;i<s.length();i++){
            char curr = s.charAt(i);

            if(!stack.isEmpty()){
                char top = stack.peek();

                if(Math.abs(curr - top)==1 || 
                   Math.abs(curr - top)==25){
                    stack.pop();
                }
                else{
                    stack.push(curr);
                }
            }
            else{
                stack.push(curr);
            }
        }
        StringBuilder result = new StringBuilder();
        for(char ch : stack){
                result.append(ch);
        }
        return result.toString();
    }
}