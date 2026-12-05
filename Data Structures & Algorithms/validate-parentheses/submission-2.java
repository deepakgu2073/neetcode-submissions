class Solution {
    public boolean isValid(String s) {
        Stack<Character> brackets = new Stack<>();
        for(int i = 0; i<s.length(); i++){
            if(s.charAt(i) == '{' || s.charAt(i) == '(' || s.charAt(i) == '['){
                brackets.push(s.charAt(i));
            }else if(s.charAt(i) == '}' || s.charAt(i) == ']' || s.charAt(i) == ')'){
                
                if(brackets.empty()) return false;
                
                    if(s.charAt(i)=='}' && brackets.peek() != '{') return false;
                    else if(s.charAt(i)==')' && brackets.peek() != '(') return false;
                    else if(s.charAt(i)==']' && brackets.peek() != '[') return false;
                    else brackets.pop();

            }else{
                return false;
            }
        }
        return brackets.empty()?true:false;
    }
}
