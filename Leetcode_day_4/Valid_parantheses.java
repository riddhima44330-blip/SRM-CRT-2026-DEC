class Solution {
    public boolean isValid(String s) {

        Stack<Character> vp = new Stack<>();

        for(char c : s.toCharArray()) {

            if(c == '(' || c == '{' || c == '[') {
                vp.push(c);
            }

            else {
                if(vp.isEmpty()) {
                    return false;
                }

                char top = vp.peek();

                if((c == ')' && top == '(') ||
                   (c == '}' && top == '{') ||
                   (c == ']' && top == '[')) {

                    vp.pop();
                }
                else {
                    return false;
                }
            }
        }

        return vp.isEmpty();
    }
}
